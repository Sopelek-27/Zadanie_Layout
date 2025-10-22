import javax.swing.*;
import java.awt.*;

public class ActionButtons extends JPanel {

    private JButton loginButton;
    private JButton cancelButton;

    public ActionButtons() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));


        loginButton = new JButton("Logowanie");



        cancelButton = new JButton("Zamknij");



        add(loginButton);
        add(cancelButton);
    }

    public JButton getLoginButton() {
        return loginButton;
    }

    public JButton getCancelButton() {
        return cancelButton;
    }
}