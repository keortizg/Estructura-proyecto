package application;

import java.net.URL;
import java.util.HashMap;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.FlowPane;

public class listCoursesController implements Initializable {
	@FXML
	private FlowPane flowCourses;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		loadCourse();
		loadAddButton();
	}

	protected void loadCourse() {
		HashMap<String, Course> map = CourseManager.getInstance().getCourses();

		for (Course c : map.values()) {
			addExistingCard(c);
		}
	}

	protected void loadAddButton() {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("AddCourse.fxml"));
			Parent addCard = loader.load();

			AddCourseController controller = loader.getController();
			controller.setParent(this);

			flowCourses.getChildren().add(addCard);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void addNewCard(String name, String period, int cutoffs) {

		Course nuevo = new Course(name, period, cutoffs);
		CourseManager.getInstance().addCourse(nuevo);

		addExistingCard(nuevo);
	}

	private void addExistingCard(Course c) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("CourseCard.fxml"));
			Parent card = loader.load();

			CourseCardController controller = loader.getController();
			controller.setParent(this);
			controller.setData(c.getName(), c.getRating(), c.getPendingTasks());
			// inserta antes del boton +
			int index = flowCourses.getChildren().size() - 1;
			
	        if (index < 0) index = 0;
	        // inserta el curso
	        flowCourses.getChildren().add(index, card);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}