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
import javafx.scene.control.Control;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Controller for the add collectible page.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class AddPageController {
	
	private static final String MAIN_GUI_FXML = "../view/MainPage.fxml";
	private static final int MINIMUM_YEAR = 1800;
	
	private Stage stage;
	
	@FXML private TextField collectibleName;
	@FXML private ComboBox<String> collectibleCondition;
	@FXML private ComboBox<Integer> collectibleYear;
	
	/**
	 * Initializes the view of the add page.
	 * 
	 * @throws SQLException
	 */
	public void initialize() throws SQLException {
		this.setupConditionComboBox();
		this.setupYearComboBox();
	}
	
	@FXML
	private void addCollectible() throws SQLException, IOException {
		
		String name = this.collectibleName.getText();
		String condition = this.collectibleCondition.getValue();
		
		boolean validInputs = this.validatInput(name, condition); 
		
		if (validInputs) {
			int year = this.collectibleYear.getValue();
			
			Collectible newCollectible = new Collectible(name, condition, year);
			LoginManager.addCollectible(newCollectible);
			this.changePage(MAIN_GUI_FXML);
		}
	}
	
	@FXML
	private void cancelAdd() throws IOException {
		this.changePage(MAIN_GUI_FXML);
	}
	
	private void changePage(String guiFXML) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource(guiFXML));
		Scene scene = new Scene(root);
		
		this.stage = (Stage) this.collectibleName.getScene().getWindow();
		this.stage.setScene(scene);
	
		this.stage.show();
	}
	
	private void setupConditionComboBox() {
		this.collectibleCondition.setItems(FXCollections.observableArrayList(LoginManager.getAllowedConditions()));
	}
	
	private void setupYearComboBox() {
		
		ObservableList<Integer> yearList = FXCollections.observableArrayList();
		
		int currentYear = Year.now().getValue();
		int earliestYear = MINIMUM_YEAR;
		while (currentYear >= earliestYear) {      
			yearList.add(currentYear);
			currentYear -= 1;    
		}
		
		this.collectibleYear.setItems(yearList);
	}
	
	private boolean validatInput(String name, String condition) {
		boolean[] validInputs = new boolean[]{true, true, true};
		
		if (name.isBlank()) {
			this.alertError(this.collectibleName);
			validInputs[0] = false;
		}
		if (condition == null || condition.isBlank()) {
			this.alertError(this.collectibleCondition);
			validInputs[1] = false;
		} 
		if (this.collectibleYear.getValue() == null) {
			this.alertError(this.collectibleYear);
			validInputs[2] = false;
		}
		
		return validInputs[0] && validInputs[1] && validInputs[2];
	}
	
	private void alertError(Control control) {
		control.setStyle("-fx-border-color: red ; -fx-border-width: 1px ;");
	}
}
