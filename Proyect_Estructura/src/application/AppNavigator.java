package application;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

public class AppNavigator {

    private static BorderPane mainRoot;

    public static void setMainRoot(BorderPane root) {
        mainRoot = root;
    }

    public static <T> T loadPage(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(AppNavigator.class.getResource(fxml + ".fxml"));
            Parent p = loader.load();
            mainRoot.setCenter(p);
            return loader.getController();
        } catch (Exception e) {
            e.printStackTrace();
        }
		return null;
        
    }
}

