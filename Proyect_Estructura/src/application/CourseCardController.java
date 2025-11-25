package application;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class CourseCardController{
	
	@FXML
	private VBox CCard;
	@FXML
	private Label nameCourse;
	@FXML
	private Label ratingCourse;
	@FXML
	private Label ptaskCourse;

	private listCoursesController parentController;

	public void setParent(listCoursesController parent) {
	    this.parentController = parent;
	}
	
	@FXML
	private void initialize() {
		CCard.setOnMouseClicked(e -> {
			openCourse();
		});
	}

    public void setData(String name, double rating, int pending) {
        nameCourse.setText(name);
        ratingCourse.setText(String.valueOf(rating));
        ptaskCourse.setText(String.valueOf(pending));
    }
	private void openCourse() {
		//Carga pagina
		CoursesController controller = AppNavigator.loadPage("Courses");;
		//envia los datos
		controller.setParent(parentController);
		controller.loadCourse(nameCourse.getText());
		
	}
    
}
