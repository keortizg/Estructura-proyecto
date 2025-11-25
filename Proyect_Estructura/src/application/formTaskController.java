package application;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.ComboBox;

import javafx.scene.control.CheckBox;

import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;

public class formTaskController {
	@FXML
	private TextField nameTask;
	@FXML
	private TextField rating;
	@FXML
	private Button Acept;
	@FXML
	private Button Cancel;
	@FXML
	private ComboBox<String> Cutoff;
	@FXML
	private TextArea descrip;
	@FXML
	private DatePicker Date;
	@FXML
	private CheckBox status;
	@FXML
	private TextField weith;

	private CoursesController parentController;

	public void setParent(CoursesController controller) {
		this.parentController = controller;
		loadCutoffs();
	}
	@FXML
	private void initialize() {

		rating.setDisable(true);
		status.setOnAction(e -> rating.setDisable(!status.isSelected()));

		Acept.setOnAction(e -> addTask());
		Cancel.setOnAction(e -> close());
	}

	private void addTask() {
		String name = nameTask.getText();
		String desc = descrip.getText();
		String weightTxt = weith.getText();
		boolean delivered = status.isSelected();

		if (name.isEmpty() || desc.isEmpty() || weightTxt.isEmpty() || Cutoff.getValue() == null
				|| Date.getValue() == null) {

			CustomAlert.show(Alert.AlertType.ERROR, "Datos inválidos", "Todos los campos son obligatorios.");
			return;
		}
		int weightVal;
		try {
			weightVal = Integer.parseInt(weightTxt);
			if (weightVal < 0 || weightVal > 100) {
				CustomAlert.show(Alert.AlertType.ERROR, "Peso inválido", "El peso debe estar entre 0 y 100.");
				return;
			}
		} catch (NumberFormatException e) {
			CustomAlert.show(Alert.AlertType.ERROR, "Peso inválido", "El peso debe ser un número entero.");
			return;
		}
		double ratingVal = 0;
		if (delivered) {
			if (rating.getText().isEmpty()) {
				CustomAlert.show(Alert.AlertType.ERROR, "Calificación inválida",
						"Debe ingresar la calificación si la tarea está entregada.");
				return;
			}
			try {
				ratingVal = Double.parseDouble(rating.getText());
			} catch (NumberFormatException e) {
				CustomAlert.show(Alert.AlertType.ERROR, "Calificación inválida", "La calificación debe ser un número.");
				return;
			}
		}
		String dateText = Date.getValue().toString();
		char cutoffChar = Cutoff.getValue().charAt(0);
		parentController.addNewTask(name, desc, dateText, ratingVal, weightVal, delivered, cutoffChar);
		CustomAlert.show(Alert.AlertType.INFORMATION, "Guardado", "Tarea agregada correctamente.");
		close();
	}

	private void close() {
		Stage stage = (Stage) Cancel.getScene().getWindow();
		stage.close();
	}

	private void loadCutoffs() {
		if (parentController == null)
			return;

		int cortes = parentController.getCurrentCourse().getCutoffs();
		for (int i = 1; i <= cortes; i++) {
			Cutoff.getItems().add(String.valueOf(i));
		}
	}
}
