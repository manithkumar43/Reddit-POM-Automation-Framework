package pomframework.utils;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public final class ManualVerificationHandler {

    private ManualVerificationHandler() {
    }

    public static void waitForManualVerification() {

        JFrame frame = new JFrame();
        frame.setAlwaysOnTop(true);

        try {
            JOptionPane.showMessageDialog(
                    frame,
                    "Please complete the CAPTCHA or security verification in Chrome.\n\n"
                    + "Click OK after completing the verification.",
                    "Manual Reddit Verification",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } finally {
            frame.dispose();
        }
    }
}