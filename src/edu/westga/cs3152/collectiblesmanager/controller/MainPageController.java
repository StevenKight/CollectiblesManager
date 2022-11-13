package edu.westga.cs3152.collectiblesmanager.controller;

import java.io.IOException;
import java.sql.SQLException;

import edu.westga.cs3152.collectiblesmanager.model.Collectible;
import edu.westga.cs3152.collectiblesmanager.model.LoginManager;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuButton;
import javafx.scene.control.SplitPane;
import javafx.scene.control.SplitPane.Divider;
import javafx.stage.Stage;

/**
 * Controller for the main collectible view page.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class MainPageController {
	
	private static final String LOGIN_GUI_FXML = "../view/Login.fxml";
	private static final String ADD_GUI_FXML = "../view/AddPage.fxml";
	
	private Stage stage;
	
	@FXML private SplitPane splitPane;
	@FXML private MenuButton userBar;
	@FXML private ListView<Collectible> collectibles;
	
	/**
	 * Initializes the view of the main view page.
	 * 
	 * @throws SQLException
	 */
	public void initialize() throws SQLException {
		
		if (this.collectibles.getItems().size() != 0) {
			this.collectibles.getItems().clear();
		}
		
		this.setupSplitPlane();
		this.collectibles.setItems(FXCollections.observableArrayList(LoginManager.getUserCollection()));
		this.userBar.setText(LoginManager.getUsername());
	}
	
	@FXML
	private void logUserOut(ActionEvent event) throws IOException {
		LoginManager.loggout();
		this.changePage(LOGIN_GUI_FXML);
	}
	
	@FXML
	private void addCollectible() throws IOException {
		this.changePage(ADD_GUI_FXML);
	}
	
	private void changePage(String guiFXML) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource(guiFXML));
		Scene scene = new Scene(root);
		
		this.stage = (Stage) this.splitPane.getScene().getWindow();
		this.stage.setScene(scene);
	
		this.stage.show();
	}
	
	private void setupSplitPlane() {
		
		for (Divider divider : this.splitPane.getDividers()) {
			double position = divider.getPosition();
			
		    divider.positionProperty().addListener(new ChangeListener<Number>() {
		        @Override 
		        public void changed(ObservableValue<? extends Number> observable, Number oldvalue, Number newvalue) {
		            divider.setPosition(position);
		        }
		    });
		}
	}
}
