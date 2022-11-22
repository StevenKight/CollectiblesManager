package edu.westga.cs3211.collectiblesmanager.controller;

import java.io.IOException;
import java.sql.SQLException;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Group;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuButton;
import javafx.scene.control.SplitPane;
import javafx.scene.control.SplitPane.Divider;

/**
 * Controller for the main collectible view page.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class MainPageController extends BaseController {

	private static final String LOGIN_GUI_FXML = "../view/Login.fxml";
	private static final String ADD_GUI_FXML = "../view/AddPage.fxml";

	@FXML
	private SplitPane splitPane;
	@FXML
	private MenuButton userBar;
	@FXML
	private ComboBox<Group> groupsBar;
	@FXML
	private ListView<Collectible> collectibles;
	
	private Group main;

	/**
	 * Initializes the view of the main view page.
	 * 
	 * @throws SQLException
	 */
	public void initialize() throws SQLException {

		this.setupSplitPlane();

		if (this.groupsBar.getItems().size() != 0) {
			this.groupsBar.getItems().clear();
		}
		
		for (Group group : GroupManager.getUserGroups()) {
			this.groupsBar.getItems().add(group);
			
			if (group.getName().equals("Main")) {
				this.main = group;
			}
		}
		
		this.displayCollectibles();
		
		this.userBar.setText(LoginManager.getUsername());
	}

	@FXML
	private void logUserOut(ActionEvent event) throws IOException {
		LoginManager.loggout();
		this.changeScene(this.splitPane, LOGIN_GUI_FXML);
	}

	@FXML
	private void addCollectible() throws IOException {
		this.changeScene(this.splitPane, ADD_GUI_FXML);
	}
	
	@FXML
	private void removeCollectible() throws IOException, SQLException {
		Collectible selected = this.collectibles.getSelectionModel().getSelectedItem();

		GroupManager.removeCollectible(selected);
		
		for (Group group : this.groupsBar.getItems()) {
	        if (group.getName().equals("Main")) {
	        	this.groupsBar.setValue(group);
	        }
	    }
		
		this.initialize();
		
	}
	
	private void displayCollectibles() throws SQLException {
		if (this.collectibles.getItems().size() != 0) {
			this.collectibles.getItems().clear();
		}
		
		ObservableList<Collectible> items = FXCollections.observableArrayList(GroupManager.getUserCollection());
		
		while (items.contains(null)) {
			items.remove(null);
		}
		
		this.collectibles.setItems(items);
		
		this.groupsBar.setValue(null);
	}

	@FXML
	private void groupChange() {
		this.collectibles.setItems(FXCollections.observableArrayList(this.groupsBar.getValue().getCollectibles()));
		
		if (this.collectibles.getItems().contains(null)) {
			this.collectibles.getItems().clear();
		}
		
		GroupManager.changeCollection(this.groupsBar.getValue());
	}

	private void setupSplitPlane() {

		for (final Divider divider : this.splitPane.getDividers()) {
			final double position = divider.getPosition();

			divider.positionProperty().addListener(new ChangeListener<Number>() {
				@Override
				public void changed(ObservableValue<? extends Number> observable, Number oldvalue, Number newvalue) {
					divider.setPosition(position);
				}
			});
		}
	}
}
