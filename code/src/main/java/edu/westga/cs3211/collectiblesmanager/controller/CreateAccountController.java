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

/**
 * CreateAccount controller
 * 
 * @author Gavin Coppola
 * @version Fall 2022
 *
 */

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

	/**
	 * Initializes the controller
	 */
	public void initialize() {
		this.setUpPasswordValidation();
		this.setupButtonEnabling();
		this.setupPasswordRules();
	}

	@FXML
	void submitAccountCreation(ActionEvent event) throws SQLException, IOException {
		if (LoginManager.containsUsername(this.usernameTextField.getText())) {
			this.showInfo(Utilities.ExceptionMessages.USERNAME_ERROR_HEADER,
					Utilities.ExceptionMessages.USERNAME_ERROR_TITLE,
					Utilities.ExceptionMessages.USERNAME_ERROR_MESSAGE);
			return;
		}
		if (LoginManager.createAccount(this.usernameTextField.getText().toLowerCase().trim(),
				this.secondPasswordTextField.getText())) {
			this.changeScene(this.accountCreateButton, Utilities.AppConstants.LOGIN_FXML);
		}
	}

	private void setupButtonEnabling() {
		this.accountCreateButton.disableProperty().bind(Bindings.isEmpty(this.usernameTextField.textProperty())
				.or(Bindings.isEmpty(this.firstPasswordTextField.textProperty())
						.or(Bindings.isEmpty(this.secondPasswordTextField.textProperty()).or(this.firstPasswordTextField
								.textProperty().isNotEqualTo(this.secondPasswordTextField.textProperty())))));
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

	private void setupPasswordRules() {
		this.firstPasswordTextField.textProperty().addListener((observable, oldValue, newValue) -> {
			if (newValue.isEmpty() || newValue.length() < 6
					|| !newValue.matches(Utilities.AppConstants.PASSWORD_REQUIREMENTS_REGEX)) {
				this.setPasswordErrorLabel(true, Utilities.ExceptionMessages.PASSWORD_REQUIREMENTS_ERROR);
				this.secondPasswordTextField.setDisable(true);
			} else {
				this.secondPasswordTextField.setDisable(false);
				this.setPasswordErrorLabel(false, "");
			}

		});

	}

	private void setPasswordErrorLabel(boolean visable, String message) {
		this.passwordErrorLabel.setVisible(visable);
		this.passwordErrorLabel.setText(message);
	}

	private void showInfo(String title, String header, String message) {
		Alert alert = new Alert(AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(message);
		alert.showAndWait();
	}
}
