package edu.westga.cs3211.collectiblesmanager.controller;

import java.io.IOException;
import java.sql.SQLException;

import edu.westga.cs3211.collectiblesmanager.model.LoginManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

/**
 * Controller for the login page.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class LoginController extends BaseController {

	private static final String GUI_FXML = "../view/MainPage.fxml";
	private static final String CREATE_ACCOUNT_FXML = "../view/CreateAccountPage.fxml";

    @FXML
    private Button createAccountButton;
	@FXML
	private TextField user;
	@FXML
	private TextField password;

	@FXML
	private void validCredentials(ActionEvent event) throws IOException, SQLException {

		if (this.crossreferenceCredentials()) {
			this.changeScene(this.user, GUI_FXML);
		} else {
			this.alertError(this.user);
			this.alertError(this.password);
		}

	}

	private boolean crossreferenceCredentials() throws SQLException {
		return LoginManager.authorize(this.user.getText(), this.password.getText());
	}

	@FXML
	void navigateToCreateAccountPage(ActionEvent event) throws IOException {
		this.changeScene(this.user, CREATE_ACCOUNT_FXML);
	}
}