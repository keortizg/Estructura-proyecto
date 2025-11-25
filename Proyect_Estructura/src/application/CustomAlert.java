package application;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;

public class CustomAlert {

    public static void show(AlertType type, String header, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("Notificación");
        alert.setHeaderText(header);
        alert.setContentText(message);

        // Estilos personalizados
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(
            CustomAlert.class.getResource("application.css").toExternalForm()
        );
        dialogPane.getStyleClass().add("custom-alert");

        alert.showAndWait();
    }
    
    public static boolean confirm(String header, String message, String yesText, String cancelText) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmación");
        alert.setHeaderText(header);
        alert.setContentText(message);

        // Estilos personalizados
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(
            CustomAlert.class.getResource("application.css").toExternalForm()
        );
        dialogPane.getStyleClass().add("custom-alert");

        ButtonType yesButton = new ButtonType(yesText);
        ButtonType cancelButton = new ButtonType(cancelText);

        alert.getButtonTypes().setAll(yesButton, cancelButton);

        return alert.showAndWait().orElse(cancelButton) == yesButton;
    }
}
