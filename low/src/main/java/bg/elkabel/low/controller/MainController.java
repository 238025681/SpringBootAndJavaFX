package bg.elkabel.low.controller;

import java.io.IOException;

import org.springframework.stereotype.Component;

import bg.elkabel.low.models.AdminsDTO;
import bg.elkabel.low.services.UserServices;
import bg.elkabel.low.tools.GeometryTool;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import net.rgielen.fxweaver.core.FxWeaver;
import net.rgielen.fxweaver.core.FxmlView;

@Component
@FxmlView("main.fxml")
public class MainController {

    private final UserServices userServices;
    private final FxWeaver fxWeaver;
    private final GeometryTool tools;
    @FXML
    private AnchorPane main_form;

    @FXML
    private TextField username;

    @FXML
    private PasswordField password;

    @FXML
    private Button loginBtn;

    @FXML
    private Button close;

    MainController(UserServices userServices, FxWeaver fxWeaver, GeometryTool tools) {
        this.userServices = userServices;
        this.fxWeaver = fxWeaver;
        this.tools = tools;

    }

    @FXML
    public void initialize() {

        loginBtn.setOnAction(event -> {
            try {
                login();
            } catch (IOException e) {

                e.printStackTrace();
            }
        });

    }

    public void close() {
        System.exit(0);
    }

    public void login() throws IOException {
        Alert alert = new Alert(AlertType.ERROR);

        if (username.getText().isEmpty() || password.getText().isEmpty()) {
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Please enter username and password");
            alert.showAndWait();
            return;
        }

        AdminsDTO admin = new AdminsDTO();
        admin.setUsername(username.getText());
        admin.setPassword(password.getText());

        if (userServices.exist(admin)) {

            loginBtn.getScene().getWindow().hide(); // Hide the current window

            Parent root = fxWeaver.loadView(TableViewController.class);
            Stage stage = new Stage();
            tools.shakingRectangle(root, stage);

        } else {
            alert.setTitle("Error");
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText("Invalid username or password");
            alert.showAndWait();
        }

    }
}
