package edu.westga.cs3211.collectiblesmanager;

import java.io.IOException;

import edu.westga.cs3211.collectiblesmanager.model.Utilities;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Entry point for the collectible manager application
 * 
 * @author Steven Kight, Garrett Brenner and Gavin Coppola
 * @version Fall 2022
 */
public class Main extends Application {

<<<<<<< HEAD
	private static final String WINDOW_TITLE = "Collectibles Manager by Steven Kight";
=======
	private static final String WINDOW_TITLE = "Collectible Manager";
	private static final String GUI_FXML = "view/Login.fxml";
>>>>>>> refs/remotes/origin/main

	@Override
	public void start(Stage primaryStage) {
		try {
			Parent root = FXMLLoader.load(getClass().getResource(Utilities.AppConstants.LOGIN_FXML));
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

}
