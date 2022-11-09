package edu.westga.cs3152.collectiblesmanager.controller;

import java.io.IOException;
import java.sql.SQLException;

import edu.westga.cs3152.collectiblesmanager.Main;
import edu.westga.cs3152.collectiblesmanager.model.Collectible;
import edu.westga.cs3152.collectiblesmanager.model.LoginManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuButton;
import javafx.scene.control.ToolBar;
import javafx.stage.Stage;

public class MainPageController {
	
	private static final String GUI_FXML = "../view/Login.fxml";
	
	private Stage stage;
	
	@FXML private ToolBar toolBar;
	@FXML private MenuButton userBar;
	@FXML private ListView<Collectible> collectibles;
	
	// TODO Document
	public void initialize() throws SQLException {
		this.collectibles.getItems().addAll(LoginManager.userCollection());
		this.userBar.setText(LoginManager.getUsername());
	}
	
	@FXML
	private void logUserOut(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource(GUI_FXML));
		Scene scene = new Scene(root);
		
		this.stage = (Stage) this.toolBar.getScene().getWindow();
		this.stage.setScene(scene);
	
		this.stage.show();
		
	}
}
