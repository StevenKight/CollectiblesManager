package edu.westga.cs3211.collectiblesmanager.controller;

import java.sql.SQLException;

import edu.westga.cs3211.collectiblesmanager.model.LoginManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class CreateAccountController extends BaseController {

	@FXML
	private Button accountCreateButton;

	@FXML
	private Label firstPasswordLabel;

	@FXML
	private TextField firstPasswordTextField;

	@FXML
	private TextArea passwordRequirementTextArea;

	@FXML
	private Label secondPasswordLabel;

	@FXML
	private TextField secondPasswordTextField;

	@FXML
	private Label titleLabel;

	@FXML
	private Label usernameLabel;

	@FXML
	private TextField usernameTextField;

	@FXML
	void submitAccountCreation(ActionEvent event) throws SQLException {
		if (LoginManager.createAccount(usernameTextField.getText(), secondPasswordTextField.getText())) {
		}
	}

	private void showInfo(String title, String header, String message) {
		javafx.scene.control.Alert alert = new javafx.scene.control.Alert(AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(message);
		alert.showAndWait();
	}
}
