package edu.westga.cs3211.collectiblesmanager.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.time.Year;
import java.util.ArrayList;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.Utilities;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

/**
 * Controller for the add collectible page.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class AddPageController extends BaseController {

	private static final int MINIMUM_YEAR = 1800;

	@FXML
	private Button submitButton;
	@FXML
	private TextField collectibleName;
	@FXML
	private ComboBox<String> collectibleCondition;
	@FXML
	private ComboBox<Integer> collectibleYear;

	/**
	 * Initializes the view of the add page.
	 * 
	 * @throws SQLException
	 */
	public void initialize() throws SQLException {
		this.setupConditionComboBox();
		this.setupYearComboBox();
		this.setupButtonEnabling();
	}

	@FXML
	private void addCollectible() throws SQLException, IOException {

		String name = this.collectibleName.getText();
		String condition = this.collectibleCondition.getValue();

		boolean validInputs = this.validateInput(name, condition);

		if (validInputs) {
			int year = this.collectibleYear.getValue();

			Collectible newCollectible = new Collectible(name, Condition.of(condition), year);

			GroupManager.addCollectible(newCollectible);
			this.changeScene(this.collectibleCondition, Utilities.AppConstants.MAIN_GUI_FXML);
		}
	}

	@FXML
	private void cancelAdd() throws IOException {
		this.changeScene(this.collectibleCondition, Utilities.AppConstants.MAIN_GUI_FXML);
	}

	private void setupConditionComboBox() {
		
		ArrayList<String> conditions = new ArrayList<String>();
		for (Condition value : Condition.values()) {
			conditions.add(value.getValue());
		}
		
		this.collectibleCondition.setItems(FXCollections.observableArrayList(conditions));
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

	private boolean validateInput(String name, String condition) {
		boolean[] validInputs = new boolean[] { true, true, true };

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

	private void setupButtonEnabling() {
		this.submitButton.disableProperty()
				.bind(Bindings.isEmpty(this.collectibleCondition.idProperty())
						.or((this.collectibleYear.valueProperty().isNull())
								.or(this.collectibleCondition.valueProperty().isNull())
								.or(Bindings.isEmpty(this.collectibleName.textProperty()))));
	}
}
