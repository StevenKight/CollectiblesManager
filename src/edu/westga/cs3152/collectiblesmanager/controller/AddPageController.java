package edu.westga.cs3152.collectiblesmanager.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.time.Year;

import edu.westga.cs3152.collectiblesmanager.Main;
import edu.westga.cs3152.collectiblesmanager.model.Collectible;
import edu.westga.cs3152.collectiblesmanager.model.LoginManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToolBar;
import javafx.stage.Stage;

public class AddPageController {
	
	private static final String MAIN_GUI_FXML = "../view/MainPage.fxml";
	
	private Stage stage;
	
	@FXML private TextField collectibleName;
	@FXML private ComboBox<String> collectibleCondition;
	@FXML private ComboBox<Integer> collectibleYear;
	@FXML private ToolBar toolBar;
	
	// TODO Document
	public void initialize() throws SQLException {
		this.setupConditionComboBox();
		this.setupYearComboBox();
	}
	
	@FXML
	// TODO Check this
	private void addCollectible() throws SQLException, IOException {
		
		String name = this.collectibleName.getText();
		String condition = this.collectibleCondition.getValue();
		int year = this.collectibleYear.getValue();
		
		// TODO Tell user what to change
		if (name.isBlank()) {
			throw new IllegalArgumentException("Name cannot be blank.");
		}
		if (condition.isBlank()) {
			throw new IllegalArgumentException("Condition cannot be blank.");
		}
		if (year <= 0) {
			throw new IllegalArgumentException("Year cannot be 0 or less.");
		}
		
		Collectible newCollectible = new Collectible(name, condition, year);
		LoginManager.addCollectible(newCollectible);
		this.changePage(MAIN_GUI_FXML);
	}
	
	private void changePage(String guiFXML) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource(guiFXML));
		Scene scene = new Scene(root);
		
		this.stage = (Stage) this.toolBar.getScene().getWindow();
		this.stage.setScene(scene);
	
		this.stage.show();
	}
	
	private void setupConditionComboBox() {
		this.collectibleCondition.setItems(FXCollections.observableArrayList(LoginManager.getAllowedConditions()));
	}
	
	private void setupYearComboBox() {
		
		ObservableList<Integer> yearList = FXCollections.observableArrayList();
		
		int currentYear = Year.now().getValue();
		int earliestYear = Main.getMinimumYear();
		while (currentYear >= earliestYear) {      
			yearList.add(currentYear);
			currentYear -= 1;    
		}
		
		this.collectibleYear.setItems(yearList);
	}
}
