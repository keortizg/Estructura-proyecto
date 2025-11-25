package application;

import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.ComboBox;

import javafx.scene.control.CheckBox;

import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;

public class formTkEditController {
	@FXML
	private TextField nameTask;
	@FXML
	private TextField rating;
	@FXML
	private Button Acept;
	@FXML
	private Button Cancel;
	@FXML
	private Button remove;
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
	private Task taskRef;

	public void setData(Task task, CoursesController parent) {
		this.taskRef = task;
		this.parentController = parent;

		loadCutoffs();

		// cargar datos en el formulario
		nameTask.setText(task.getName());
		descrip.setText(task.getDescrip());
		Date.setValue(LocalDate.parse(task.getDate()));
		weith.setText(String.valueOf(task.getWeith()));

		status.setSelected(task.isStatus());
		rating.setDisable(!task.isStatus());
		rating.setText(String.valueOf(task.getRating()));

		Cutoff.setValue(String.valueOf(task.getCutoff()));
	}

	@FXML
	private void initialize() {

		rating.setDisable(true);
		status.setOnAction(e -> rating.setDisable(!status.isSelected()));

		Acept.setOnAction(e -> editTask());
		Cancel.setOnAction(e -> close());
		remove.setOnAction(e -> removeTask());
	}

	private void editTask() {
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
		taskRef.setName(name);
		taskRef.setDescrip(desc);
		taskRef.setFecha(dateText);
		taskRef.setWeith(weightVal);
		taskRef.setRating(ratingVal);

		if (delivered)
			taskRef.setStatus(true);

		taskRef.setCutoff(cutoffChar);
		parentController.loadTask();
		parentController.loadAddButton();
		CustomAlert.show(Alert.AlertType.INFORMATION, "Guardado", "Tarea editada correctamente.");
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

	private void removeTask() {

		boolean confirmed = CustomAlert.confirm("¿Eliminar tarea?", "Esta acción no se puede deshacer.", "Eliminar",
				"Cancelar");

		if (!confirmed)
			return;

		parentController.getCurrentCourse().removeTask(taskRef);
		parentController.loadTask();
		parentController.loadAddButton();
		parentController.updateCounters();
		close();

		CustomAlert.show(Alert.AlertType.INFORMATION, "Eliminado", "La tarea ha sido eliminada correctamente.");
	}
}
