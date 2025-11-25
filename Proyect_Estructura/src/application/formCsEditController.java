package application;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class formCsEditController {
	@FXML
	private TextField nameCourse;
	@FXML
	private TextField Cutoffs;
	@FXML
	private ComboBox<String> Period;
	@FXML
	private Button Acept;
	@FXML
	private Button Cancel;
	@FXML
	private Button remove;
	
    private listCoursesController parentController;
    
    private Course courseRef;

    public void setParent(listCoursesController controller) {
        this.parentController = controller;
    }
    
    @FXML
    private void initialize() {
    	loadOrdinals();
        Acept.setOnAction(e -> editCourse());
        Cancel.setOnAction(e -> close());
        remove.setOnAction(e -> removeCourse());
    }
    public void setData(Course course) {
        this.courseRef = course;

        // cargar datos en los campos
        nameCourse.setText(course.getName());
        Cutoffs.setText(String.valueOf(course.getCutoffs()));
        Period.setValue(course.getPeriod());
    }
    private void editCourse() {
        String name = nameCourse.getText();
        String cutoffs= Cutoffs.getText();
        String period = Period.getValue();
        if (name.isEmpty() || period==null || cutoffs.isEmpty()) {
        	CustomAlert.show(Alert.AlertType.ERROR,"Dato Invalido","Todos los campos son obligatorios.");
            return;
        }
        int numCutoffs;
        try {
            numCutoffs = Integer.parseInt(cutoffs);
            if (numCutoffs <= 0) {
            	CustomAlert.show(Alert.AlertType.ERROR,"Dato Invalido","El numero de cortes debe ser un entero positivo.");
                return;
            }
        } catch (NumberFormatException e) {
        	CustomAlert.show(Alert.AlertType.ERROR,"Dato Invalido","El numero de cortes debe ser un numero entero.");
            return;
        }
        courseRef.setName(name);
        courseRef.setCutoffs(numCutoffs);
        courseRef.setPeriod(period);
        
        CustomAlert.show(Alert.AlertType.INFORMATION, "Guardado", "Curso agregado correctamente.");
        parentController.loadCourse();
        parentController.loadAddButton();
        close();
    }
    private void close() {
        Stage stage = (Stage) Cancel.getScene().getWindow();
        stage.close();
    }
    private void removeCourse() {
    	
        boolean confirm = CustomAlert.confirm(
                "¿Eliminar curso?",
                "¿Desea eliminar el curso '" + courseRef.getName() + "'?\nEsta acción no se puede deshacer.","Eliminar",
        		"Cancelar");

        if (!confirm) return;

        // eliminar del CourseManager
        CourseManager.getInstance().getCourses().remove(courseRef.getName());

        parentController.loadCourse();
        parentController.loadAddButton();
        
        AppNavigator.loadPage("listCourses");
        close();
    }
    private void loadOrdinals() {
        String[] ordinals = {
            "Primero", "Segundo", "Tercero", "Cuarto",
            "Quinto", "Sexto", "Séptimo", "Octavo",
            "Noveno", "Décimo", "Undécimo", "Duodécimo",
            "Decimotercero", "Decimocuarto", "Decimoquinto", "Decimosexto"
        };

        Period.getItems().addAll(ordinals);
    }
}
