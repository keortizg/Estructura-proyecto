package application;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class ProductivityCardFactory {

    public static VBox create(String name, int total, int completed, int pending,
                              double productivity, double partialGrade) {

        VBox box = new VBox(4);
        box.getStyleClass().add("productivity-card");
        box.setPadding(new Insets(10));

        Label title = new Label(name);
        title.getStyleClass().add("productivity-title");

        Label info1 = new Label("Tareas: " + total);
        Label info2 = new Label("Completadas: " + completed);
        Label info3 = new Label("Pendientes: " + pending);
        Label info4 = new Label(String.format("Productividad: %.1f%%", productivity));
        Label info5 = new Label(String.format("Calificación parcial: %.2f", partialGrade));

        box.getChildren().addAll(title, info1, info2, info3, info4, info5);

        return box;
    }
}
