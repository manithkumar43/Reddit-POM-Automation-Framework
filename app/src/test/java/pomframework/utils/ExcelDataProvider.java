
package pomframework.utils;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

/**
 * Reads rows from an Excel workbook and exposes them to TestNG as strings.
 */
public final class ExcelDataProvider {

    private static final String DEFAULT_RESOURCE =
            "/testdata/TestData.xlsx";

    private ExcelDataProvider() {
    }

    @DataProvider(name = "excelData")
    public static Object[][] excelData(Method testMethod) {

        List<String[]> rows =
                readSheet("", testMethod, "test data");

        if (rows.isEmpty() || rows.get(0).length == 0) {
            throw new IllegalArgumentException(
                    "The selected Excel sheet has no header row.");
        }

        if (rows.size() == 1) {
            throw new IllegalArgumentException(
                    "The selected Excel sheet contains no data rows.");
        }

        return rows.subList(1, rows.size())
                .toArray(Object[][]::new);
    }

    @DataProvider(name = "loginData")
    public static Object[][] loginData(Method testMethod) {

        List<String[]> rows =
                readSheet("LoginData", testMethod, "login data");

        if (rows.isEmpty()) {
            throw new IllegalArgumentException(
                    "The selected Excel sheet has no header row.");
        }

        String[] header = rows.get(0);

        int usernameColumn = findColumn(header, "username");
        int passwordColumn = findColumn(header, "password");

        List<Object[]> loginRows = new ArrayList<>();

        for (int i = 1; i < rows.size(); i++) {

            String[] row = rows.get(i);

            String username = row[usernameColumn].trim();
            String password = row[passwordColumn].trim();

            if (username.isEmpty() && password.isEmpty()) {
                continue;
            }

            if (username.isEmpty() || password.isEmpty()) {
                throw new IllegalArgumentException(
                        "Excel login data row " + (i + 1)
                                + " must contain both username and password.");
            }

            loginRows.add(new Object[]{username, password});
        }

        if (loginRows.isEmpty()) {
            throw new IllegalArgumentException(
                    "The selected Excel sheet contains no login data rows.");
        }

        return loginRows.toArray(Object[][]::new);
    }

    /**
     * Provides login credentials and email test data
     * for TC-004 and TC-005.
     */
    @DataProvider(name = "emailNegativeData")
    public static Object[][] emailNegativeData(Method testMethod) {

        List<String[]> loginRows =
                readNamedSheet("LoginData", testMethod, "login data");

        List<String[]> emailRows =
                readNamedSheet(
                        "EmailPasswordData",
                        testMethod,
                        "email test data");

        if (loginRows.isEmpty() || emailRows.isEmpty()) {
            throw new IllegalArgumentException(
                    "LoginData or EmailPasswordData sheet is empty.");
        }

        String[] loginHeader = loginRows.get(0);
        String[] emailHeader = emailRows.get(0);

        int usernameColumn =
                findColumn(loginHeader, "username");

        int loginPasswordColumn =
                findColumn(loginHeader, "password");

        int validEmailColumn =
                findColumn(emailHeader, "ValidEmail");

        int validPasswordColumn =
                findColumn(emailHeader, "ValidPassword");

        int invalidEmailColumn =
                findColumn(emailHeader, "InvalidEmail");

        int invalidPasswordColumn =
                findColumn(emailHeader, "InvalidPassword");

        List<Object[]> testData = new ArrayList<>();

        for (int i = 1; i < loginRows.size(); i++) {

            String[] loginRow = loginRows.get(i);

            String username = loginRow[usernameColumn].trim();
            String loginPassword =
                    loginRow[loginPasswordColumn].trim();

            if (username.isEmpty() && loginPassword.isEmpty()) {
                continue;
            }

            if (username.isEmpty() || loginPassword.isEmpty()) {
                throw new IllegalArgumentException(
                        "Invalid login data at row " + (i + 1));
            }

            for (int j = 1; j < emailRows.size(); j++) {

                String[] emailRow = emailRows.get(j);

                String validEmail =
                        emailRow[validEmailColumn].trim();

                String validPassword =
                        emailRow[validPasswordColumn].trim();

                String invalidEmail =
                        emailRow[invalidEmailColumn].trim();

                String invalidPassword =
                        emailRow[invalidPasswordColumn].trim();

                if (validEmail.isEmpty()
                        && validPassword.isEmpty()
                        && invalidEmail.isEmpty()
                        && invalidPassword.isEmpty()) {
                    continue;
                }

                if (validEmail.isEmpty()
                        || validPassword.isEmpty()
                        || invalidEmail.isEmpty()
                        || invalidPassword.isEmpty()) {
                    throw new IllegalArgumentException(
                            "Email test data row " + (j + 1)
                                    + " must contain all four values.");
                }

                testData.add(new Object[]{
                        username,
                        loginPassword,
                        validEmail,
                        validPassword,
                        invalidEmail,
                        invalidPassword
                });
            }
        }

        if (testData.isEmpty()) {
            throw new IllegalArgumentException(
                    "No valid email negative test data found.");
        }

        return testData.toArray(Object[][]::new);
    }

    private static List<String[]> readSheet(
            String defaultSheet,
            Method testMethod,
            String dataType) {

        String filePath =
                System.getProperty("testDataFile", "").trim();

        String sheetName =
                System.getProperty("testDataSheet", defaultSheet).trim();

        try (InputStream input = openWorkbook(filePath);
             Workbook workbook = WorkbookFactory.create(input)) {

            Sheet sheet = sheetName.isEmpty()
                    ? workbook.getSheetAt(0)
                    : workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Excel sheet '" + sheetName + "' was not found.");
            }

            return readRows(sheet, workbook);

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Could not read Excel " + dataType
                            + " for " + testMethod.getName() + ".",
                    exception);
        }
    }

    private static List<String[]> readNamedSheet(
            String sheetName,
            Method testMethod,
            String dataType) {

        String filePath =
                System.getProperty("testDataFile", "").trim();

        try (InputStream input = openWorkbook(filePath);
             Workbook workbook = WorkbookFactory.create(input)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Excel sheet '" + sheetName + "' was not found.");
            }

            return readRows(sheet, workbook);

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Could not read Excel " + dataType
                            + " for " + testMethod.getName() + ".",
                    exception);
        }
    }

    private static List<String[]> readRows(
            Sheet sheet,
            Workbook workbook) {

        Row header = sheet.getRow(sheet.getFirstRowNum());

        if (header == null || header.getLastCellNum() < 1) {
            return new ArrayList<>();
        }

        int columnCount = header.getLastCellNum();

        DataFormatter formatter = new DataFormatter();

        FormulaEvaluator evaluator =
                workbook.getCreationHelper().createFormulaEvaluator();

        List<String[]> rows = new ArrayList<>();

        rows.add(readRow(
                header, columnCount, formatter, evaluator));

        for (int rowIndex = sheet.getFirstRowNum() + 1;
             rowIndex <= sheet.getLastRowNum();
             rowIndex++) {

            Row row = sheet.getRow(rowIndex);

            if (row == null) {
                continue;
            }

            String[] values = readRow(
                    row, columnCount, formatter, evaluator);

            boolean hasValue = false;

            for (String value : values) {
                if (!value.isBlank()) {
                    hasValue = true;
                    break;
                }
            }

            if (hasValue) {
                rows.add(values);
            }
        }

        return rows;
    }

    private static String[] readRow(
            Row row,
            int columnCount,
            DataFormatter formatter,
            FormulaEvaluator evaluator) {

        String[] values = new String[columnCount];

        for (int column = 0; column < columnCount; column++) {

            Cell cell = row.getCell(
                    column,
                    Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);

            values[column] = cell == null
                    ? ""
                    : formatter.formatCellValue(cell, evaluator);
        }

        return values;
    }

    private static int findColumn(
            String[] header,
            String columnName) {

        for (int column = 0; column < header.length; column++) {

            if (header[column].trim()
                    .equalsIgnoreCase(columnName)) {
                return column;
            }
        }

        throw new IllegalArgumentException(
                "Excel sheet must have a '"
                        + columnName + "' column.");
    }

    private static InputStream openWorkbook(
            String filePath) throws IOException {

        if (!filePath.isEmpty()) {
            return Files.newInputStream(Path.of(filePath));
        }

        InputStream input =
                ExcelDataProvider.class.getResourceAsStream(
                        DEFAULT_RESOURCE);

        if (input == null) {
            throw new IllegalStateException(
                    "Default Excel file was not found at "
                            + DEFAULT_RESOURCE + ".");
        }

        return input;
    }
}
