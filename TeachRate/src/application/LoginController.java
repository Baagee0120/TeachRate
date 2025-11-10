package application;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private final UserDAO userDAO = new UserDAO();

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Бүх талбарыг бөглөнө үү!");
            return;
        }

        if (userDAO.login(username, password)) {
            showError("Амжилттай нэвтэрлээ!");
            // TODO: Open dashboard
        } else {
            showError("Нэр эсвэл нууц үг буруу!");
        }
    }

    @FXML
    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Бүртгэхэд нэр, нууц үг шаардлагатай!");
            return;
        }

        if (userDAO.register(username, password)) {
            showError("Амжилттай бүртгэгдлээ! Одоо нэвтэрнэ үү.");
        } else {
            showError("Энэ нэр аль хэдийн бүртгэгдсэн байна.");
        }
    }

    private void showError(String msg) {
        errorLabel.setText(msg);
        errorLabel.setVisible(true);
    }
}