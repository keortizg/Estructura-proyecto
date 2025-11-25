package application;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AddCourseController {
	@FXML
	private VBox AddC;

	private listCoursesController parentController;

	public void setParent(listCoursesController controller) {
		this.parentController = controller;
	}

	@FXML
	private void initialize() {
		AddC.setOnMouseClicked(e -> {
			viewForm();
		});
	}

	public void viewForm() {
		Stage stage = new Stage();
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("formCourse.fxml"));
			Parent root = loader.load();
			Scene form = new Scene(root);
			formCourseController controller = loader.getController();
			controller.setParent(parentController);
			stage.setScene(form);
			stage.setTitle("Agregar Curso");
			stage.show();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}