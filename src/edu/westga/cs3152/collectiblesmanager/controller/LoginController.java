package edu.westga.cs3152.collectiblesmanager.controller;

import java.io.IOException;
import java.sql.SQLException;

import edu.westga.cs3152.collectiblesmanager.model.LoginManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Control;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Controller for the login page.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class LoginController {
	
	private static final String GUI_FXML = "../view/MainPage.fxml";
	
	private Stage stage;
	
	@FXML private TextField user;
	@FXML private TextField password;
	
	@FXML
	private void validCredentials(ActionEvent event) throws IOException, SQLException {
		
		if (this.crossreferenceCredentials()) {
			this.changeScene(event);
		} else {
			this.alertError(this.user);
			this.alertError(this.password);
		}
		
	}

	private boolean crossreferenceCredentials() throws SQLException {
		return LoginManager.authorize(this.user.getText(), this.password.getText());
	}
	
	private void changeScene(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource(GUI_FXML));
		Scene scene = new Scene(root);
		
		this.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
		this.stage.setScene(scene);

		this.stage.show();
	}
	
	private void alertError(Control control) {
		control.setStyle("-fx-border-color: red ; -fx-border-width: 1px ;");
	}
}