package application;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class AddTaskController {
	@FXML
	private HBox AddT;
	
	private CoursesController parentController;

	public void setParent(CoursesController controller) {
		this.parentController = controller;
	}
	
	@FXML
	private void initialize() {
		AddT.setOnMouseClicked(e -> {
			viewForm();
		});
	}
	public void viewForm() {
		Stage stage = new Stage();
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("formTask.fxml"));
			Parent root = loader.load();
			Scene form = new Scene(root);
			formTaskController controller = loader.getController();
			controller.setParent(parentController);
			stage.setScene(form);
			stage.setTitle("Agregar Tarea");
			stage.show();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
