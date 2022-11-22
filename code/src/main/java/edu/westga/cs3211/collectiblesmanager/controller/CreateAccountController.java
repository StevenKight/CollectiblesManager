package edu.westga.cs3211.collectiblesmanager.controller;

import java.io.IOException;
import java.sql.SQLException;

import edu.westga.cs3211.collectiblesmanager.model.LoginManager;
import edu.westga.cs3211.collectiblesmanager.model.Utilities;
import javafx.beans.binding.Bindings;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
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
	private Label passwordErrorLabel;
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

	public void initialize() {
		this.setUpPasswordValidation();
		this.setupButtonEnabling();
	}

	@FXML
	void submitAccountCreation(ActionEvent event) throws SQLException, IOException {
		if (LoginManager.containsUsername(this.usernameTextField.getText())) {
			this.showInfo("Username Error", "Username already exists.", "Please choose a new username");
			return;
		}
		if (LoginManager.createAccount(this.usernameTextField.getText(), this.secondPasswordTextField.getText())) {
			this.changeScene(this.accountCreateButton, Utilities.AppConstants.LOGIN_FXML);
		}
	}

	private void showInfo(String title, String header, String message) {
		Alert alert = new Alert(AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(message);
		alert.showAndWait();
	}

	private void setupButtonEnabling() {
		this.accountCreateButton.disableProperty().bind(Bindings.isEmpty(this.usernameTextField.textProperty())
				.or(Bindings.isEmpty(this.firstPasswordTextField.textProperty())
						.or(Bindings.isEmpty(this.secondPasswordTextField.textProperty()).or(this.firstPasswordTextField
								.textProperty().isNotEqualTo(this.secondPasswordTextField.textProperty())))));
	}

	private void setPasswordErrorLabel(boolean visable, String message) {
		this.passwordErrorLabel.setVisible(visable);
		this.passwordErrorLabel.setText(message);
	}

	private void setUpPasswordValidation() {
		this.secondPasswordTextField.textProperty().addListener((observable, oldValue, newValue) -> {
			if (!newValue.matches(this.firstPasswordTextField.textProperty().get())) {
				this.setPasswordErrorLabel(true, Utilities.ExceptionMessages.PASSWORD_MATCH_ERROR);
			} else {
				this.setPasswordErrorLabel(false, "");
			}

		});
	}
}
