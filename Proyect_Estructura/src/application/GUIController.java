package application;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class GUIController implements Initializable {
	@FXML
	private BorderPane BackBox;
	@FXML
	private HBox Header;
	@FXML
	private Label Lblheader;
	@FXML
	private HBox Footer;
	@FXML
	private Button BtnCourses;
	@FXML
	private Button BtnCalendar;
	@FXML
	private Button BtnProduct;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		AppNavigator.setMainRoot(BackBox);
		CourseManager.getInstance().autoCompleteExpiredTasks();
		inicialStatus();
		BtnCourses.setOnAction(e -> {
			setActive(BtnCourses);
			setHeader(BtnCourses);
			loadPage("listCourses");
		});
		BtnCalendar.setOnAction(e -> {
			setActive(BtnCalendar);
			setHeader(BtnCalendar);
			loadPage("Calendar");
		});
		BtnProduct.setOnAction(e -> {
			setActive(BtnProduct);
			setHeader(BtnProduct);
			loadPage("Productivity");
		});
	}
	private void inicialStatus() {
		setActive(BtnCourses);
		setHeader(BtnCourses);
		loadPage("listCourses");
	}
	private void setActive(Button aButton){
	    // Quitar clase "active" de todos
	    BtnCourses.getStyleClass().remove("active");
	    BtnCalendar.getStyleClass().remove("active");
	    BtnProduct.getStyleClass().remove("active");

	    // Agregar clase al botón seleccionado
	    aButton.getStyleClass().add("active");
	}
	private void setHeader(Button aButton){
		Node graphic = aButton.getGraphic();
		if (graphic instanceof VBox vbox) {
			for (Node n : vbox.getChildren()) {
				if (n instanceof Label lbl) {
					Lblheader.setText(lbl.getText());
					
				}
			}
		}
	}
	private void loadPage(String page) {
		Parent root = null;
		try {
			root = FXMLLoader.load(getClass().getResource(page+".fxml"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		BackBox.setCenter(root);
	}
}
