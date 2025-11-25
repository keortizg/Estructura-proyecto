package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;

public class TaskCardController {
	@FXML
	private HBox CTask;
	@FXML
	private Label taksName;
	@FXML
	private Label date;
	@FXML
	private Label status;
	@FXML
	private Label rating;

	private Task taskRef; // referencia a la tarea real
	private CoursesController parentController;
	
	@FXML
	private void initialize() {
		CTask.setOnMouseClicked(e -> {
			openTask();
		});
	}

	public void setData(Task t, CoursesController parent) {
		this.taskRef = t;
		this.parentController = parent;
		taksName.setText(t.getName());
		this.rating.setText(String.valueOf(t.getRating()));
		this.date.setText(t.getDate());
		if (t.isStatus()) {
			this.status.setText("Entregada");
		} else {
			this.status.setText("Pendiente");
		}
		parent.updateCounters();
	}

	public void openTask() {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("formTkEdit.fxml"));
			Parent root = loader.load();

			formTkEditController controller = loader.getController();
			controller.setData(taskRef, parentController);

			Stage st = new Stage();
			st.setScene(new Scene(root));
			st.setTitle("Editar tarea");
			st.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
