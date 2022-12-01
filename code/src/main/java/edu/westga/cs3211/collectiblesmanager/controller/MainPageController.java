package edu.westga.cs3211.collectiblesmanager.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Group;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;
import edu.westga.cs3211.collectiblesmanager.model.Utilities;
import javafx.beans.binding.Bindings;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.SplitPane;
import javafx.scene.control.SplitPane.Divider;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;

/**
 * Controller for the main collectible view page.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class MainPageController extends BaseController {

	@FXML
	private SplitPane splitPane;
	@FXML
	private MenuButton userBar;
	@FXML
	private ComboBox<Group> groupsBar;
	@FXML
	private ListView<Collectible> collectibles;

	@FXML
	private Button manageGroupsButton;

	@FXML
	private Button addGroupButton;

	@FXML
	private Button removeGroupButton;

	@FXML
	private Button removeItemButton;

	private Group main;

	private VBox vbox;

	@FXML
	private Button manageGroupCloseButton;

	@FXML
	private Label manageGroupCollectibleLabel;

	@FXML
	private ScrollPane manageGroupScrollPane;

	/**
	 * Initializes the view of the main view page.
	 * 
	 * @throws SQLException
	 */
	public void initialize() throws SQLException {
		this.setupButtonEnabling();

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
		this.changeScene(this.splitPane, Utilities.AppConstants.LOGIN_FXML);
	}

	@FXML
	private void addCollectible() throws IOException {
		this.changeScene(this.splitPane, Utilities.AppConstants.ADD_GUI_FXML);
	}

	@FXML
	private void removeCollectible() throws IOException, SQLException {
		Collectible selected = this.collectibles.getSelectionModel().getSelectedItem();

		GroupManager.removeCollectible(selected);

		this.resetGroupSelection();

		this.initialize();

	}

	private void resetGroupSelection() {
		for (Group group : this.groupsBar.getItems()) {
			if (group.getName().equals("Main")) {
				this.groupsBar.setValue(group);
			}
		}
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

		if (this.groupsBar.getValue() != null) {
			this.collectibles.setItems(FXCollections.observableArrayList(this.groupsBar.getValue().getCollectibles()));

			if (this.collectibles.getItems().contains(null)) {
				this.collectibles.getItems().clear();
			}

			GroupManager.changeCollection(this.groupsBar.getValue());
		}
	}

	private void setupButtonEnabling() {
		this.removeItemButton.disableProperty()
				.bind(Bindings.isEmpty(this.collectibles.getSelectionModel().getSelectedItems()));
		this.manageGroupsButton.disableProperty()
				.bind(Bindings.isEmpty(this.collectibles.getSelectionModel().getSelectedItems()));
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

	@FXML
	void closeManageGroup(ActionEvent event) throws IOException {
		this.changeScene(this.manageGroupCloseButton, Utilities.AppConstants.MAIN_GUI_FXML);
	}

	@FXML
	void manageGroups(ActionEvent event) throws IOException, SQLException {
		this.showManageGroups(this.collectibles.getSelectionModel().getSelectedItem());
	}

	@FXML
	void addGroup() throws IOException, SQLException {
		TextInputDialog dialog = new TextInputDialog();
		dialog.setTitle("Add group");
		dialog.setHeaderText(null);
		dialog.setContentText("Please enter your group name:");

		Optional<String> result = dialog.showAndWait();
		if (result.isPresent()) {
			GroupManager.addUserGroup(result.get());
			this.initialize();
		}
	}

	@FXML
	void removeGroup() throws IOException, SQLException {
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Remove group");
		alert.setHeaderText(null);
		alert.setContentText("Are you ok with deleting this group?");

		Optional<ButtonType> result = alert.showAndWait();

		Group selected = this.groupsBar.getValue();
		boolean validRemove = selected != null && !selected.getName().equals("Main");
		if (result.get() == ButtonType.OK && validRemove) {
			GroupManager.removeUserGroup(selected.getName());
			this.initialize();
			this.resetGroupSelection();
		}
	}

	/**
	 * Opens a Confirmation Alert with checkboxes to manage groups
	 * 
	 * @param collectible the collectible to manage
	 * 
	 * @throws SQLException
	 */
	private void showManageGroups(Collectible collectible) throws SQLException {
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Manage Groups");
		alert.setHeaderText(collectible.getName());
		alert.setContentText("Collectible");

		ScrollPane scrollPane = new ScrollPane();

		scrollPane.setContent(this.updateCheckBoxes(collectible));
		scrollPane.setMinWidth(300);
		alert.getDialogPane().setContent(scrollPane);

		alert.showAndWait();
		this.initialize();
	}

	/**
	 * Loops through the groups for this user and adds checkboxes to the vbox
	 * 
	 * @return VBox the VBox with checkboxes
	 * @param collectible the collectible to check
	 * @throws SQLException
	 */
	private VBox updateCheckBoxes(Collectible collectible) throws SQLException {
		VBox vbox = new VBox();
		for (Group group : GroupManager.getUserGroups()) {
			if (!group.getName().equals("Main")) {
				CheckBox checkbox = new GroupCheckBox(group.getName());
				if (group.contains(collectible)) {
					checkbox.setSelected(true);
				}

				checkbox.selectedProperty().addListener((obs, wasChecked, isNowChecked) -> {
					if (isNowChecked) {

						try {
							GroupManager.addCollectibleToGroup(collectible, checkbox.getText());
						} catch (SQLException e) {
							e.printStackTrace();
						}
					} else {
						try {
							GroupManager.removeCollectibleFromGroup(collectible, checkbox.getText());
						} catch (SQLException e) {
							e.printStackTrace();
						}
					}
				});

				vbox.getChildren().add(checkbox);
			}
		}
		return vbox;
	}

	private final class GroupCheckBox extends CheckBox {

		GroupCheckBox(String groupName) {
			this.setText(groupName);
		}

	}
}
