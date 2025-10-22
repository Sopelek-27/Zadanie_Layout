import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AuthSystem extends JFrame {

    private AuthForm authForm;
    private ActionButtons actionButtons;
    private CredentialValidator validator;

    public AuthSystem() {
        super("Logowanie");
        validator = new CredentialValidator();
        setupInterface();
    }

    private void setupInterface() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));


        authForm = new AuthForm();
        add(authForm, BorderLayout.CENTER);
        actionButtons = new ActionButtons();
        add(actionButtons, BorderLayout.SOUTH);

        finalizeWindowSetup();

        attachButtonListeners();
    }


    private void finalizeWindowSetup() {
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    private void attachButtonListeners() {
        actionButtons.getLoginButton().addActionListener(e -> processLogin());
        actionButtons.getCancelButton().addActionListener(e -> System.exit(0));
    }

    private void processLogin() {
        String user = authForm.getUsername();
        char[] pass = authForm.getPassword();
        if (validator.validateCredentials(user, pass)) {
            JOptionPane.showMessageDialog(this,
                    "Checking credentials...",
                    "Login Process",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Too many attempts! Remaining: " + validator.getAttemptsLeft(),
                    "Login Failed",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AuthSystem());
    }
}