package edu.westga.cs3152.collectiblesmanager;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Entry point for the collectibles manager application
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class Main extends Application {

	private static final String WINDOW_TITLE = "Collectibles Manager by Steven Kight";
	private static final String GUI_FXML = "view/Login.fxml";
	private static final String DATABASE_DB = "collectiblesDatabase.db";
	private static final int MINIMUM_YEAR = 1800;

	@Override
	public void start(Stage primaryStage) {
		try {
			Parent root = FXMLLoader.load(getClass().getResource(GUI_FXML));
			Scene scene = new Scene(root);
			primaryStage.setScene(scene);
			primaryStage.setTitle(WINDOW_TITLE);
			primaryStage.show();
		} catch (IllegalStateException | IOException anException) {
			anException.printStackTrace();
		}
	}

	/**
	 * Launches the application
	 * 
	 * @pre none
	 * @post none
	 * 
	 * @param args not used
	 */
	public static void main(String[] args) {
		launch(args);
	}

	// TODO Should I do this?
	public static String getDatabaseDb() {
		return DATABASE_DB;
	}
	
	public static int getMinimumYear() {
		return MINIMUM_YEAR;
	}
	
}
