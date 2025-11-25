package application;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class formCourseController {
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
	
    private listCoursesController parentController;

    public void setParent(listCoursesController controller) {
        this.parentController = controller;
    }
    
    @FXML
    private void initialize() {
    	loadOrdinals();
        Acept.setOnAction(e -> addCourse());
        Cancel.setOnAction(e -> close());
    }
    
    private void addCourse() {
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
        parentController.addNewCard(name, period, numCutoffs);
        CustomAlert.show(Alert.AlertType.INFORMATION, "Guardado", "Curso agregado correctamente.");
        close();
    }
    private void close() {
        Stage stage = (Stage) Cancel.getScene().getWindow();
        stage.close();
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
