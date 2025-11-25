package application;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class CoursesController {

	private Course currentCourse;

	@FXML
	private FlowPane tasks;
	@FXML
	private Button cconfig;
	@FXML
	private Label nameCourse;
	@FXML
	private Label cutoff;
	@FXML
	private Label taskC;
	@FXML
	private Label taskP;
	@FXML
	private Label rating;
	@FXML
	private Label period;

	private listCoursesController parentController;

	public void setParent(listCoursesController controller) {
		this.parentController = controller;
	}

	public void loadCourse(String name) {

		this.currentCourse = CourseManager.getInstance().getCourses().get(name);

		// carga los valores en la pagina
		nameCourse.setText(currentCourse.getName());
		rating.setText(String.valueOf(currentCourse.getRating()));
		cutoff.setText(String.valueOf(currentCourse.getCutoffs()));
		taskP.setText(String.valueOf(currentCourse.getPendingTasks()));
		taskC.setText(String.valueOf(currentCourse.getCompleteTask()));
		period.setText(currentCourse.getPeriod());
		loadTask();
		loadAddButton();
	}
	@FXML
	public void initialize() {
		cconfig.setOnAction(e -> {configCourse();});
	}
	public void configCourse() {
		Stage stage = new Stage();
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("formCsEdit.fxml"));
			Parent root = loader.load();
			Scene form = new Scene(root);
			formCsEditController controller = loader.getController();
			controller.setParent(parentController);
	        controller.setData(currentCourse);
			stage.setScene(form);
			stage.setTitle("Editar Curso");
			stage.show();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	protected void loadTask() {
		tasks.getChildren().clear();

		Task temp = currentCourse.getHead();
		while (temp != null) {
			addExistingTask(temp);
			temp = temp.next;
		}
	}

	protected void loadAddButton() {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("AddTask.fxml"));
			Parent addCard = loader.load();

			AddTaskController controller = loader.getController();
			controller.setParent(this);

			tasks.getChildren().add(addCard);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void addNewTask(String name, String descrip, String date, double rating, double weith, boolean status,char cutoff) {

		// Crear la nueva tarea
		Task neo = new Task(name, descrip, date, rating, weith, status, cutoff);
		// Agregarla al curso actual
		currentCourse.addTask(neo);
		// Insertarla visualmente en la página
		addExistingTask(neo);

		//Actualizar contadores y rating en interfaz
		taskP.setText(String.valueOf(currentCourse.getPendingTasks()));
		taskC.setText(String.valueOf(currentCourse.getCompleteTask()));
		currentCourse.calculateRating();
	}

	private void addExistingTask(Task t) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("TaskCard.fxml"));
			Parent card = loader.load();

			TaskCardController controller = loader.getController();
			controller.setData(t, this);
			// inserta antes del boton +
			int index = tasks.getChildren().size() - 1;

			if (index < 0)
				index = 0;
			// inserta Tarea
			tasks.getChildren().add(index, card);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void updateCounters() {
	    taskP.setText(String.valueOf(currentCourse.getPendingTasks()));
	    taskC.setText(String.valueOf(currentCourse.getCompleteTask()));
	    currentCourse.calculateRating();
	}
	public Course getCurrentCourse() {
	    return currentCourse;
	}
}
