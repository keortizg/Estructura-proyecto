package application;

import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class ProductivityController implements Initializable {

    @FXML private Label totalTasksLabel;
    @FXML private Label completedTasksLabel;
    @FXML private Label pendingTasksLabel;
    @FXML private Label globalProductivityLabel;

    @FXML private VBox coursesStatsBox;  // Contenedor donde agregamos estadísticas por curso

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadGlobalStats();
        loadCourseStats();
    }

    private void loadGlobalStats() {

        int total = 0;
        int completed = 0;
        int pending = 0;

        for (Course c : CourseManager.getInstance().getCourses().values()) {

            total += c.getCompleteTask() + c.getPendingTasks();
            completed += c.getCompleteTask();
            pending += c.getPendingTasks();
        }

        totalTasksLabel.setText(String.valueOf(total));
        completedTasksLabel.setText(String.valueOf(completed));
        pendingTasksLabel.setText(String.valueOf(pending));

        double productivity = (total == 0) ? 0 : (completed * 100.0 / total);
        globalProductivityLabel.setText(String.format("%.1f%%", productivity));
    }

    private void loadCourseStats() {

        coursesStatsBox.getChildren().clear();

        for (Map.Entry<String, Course> entry : CourseManager.getInstance().getCourses().entrySet()) {

            String name = entry.getKey();
            Course c = entry.getValue();

            int total = c.getCompleteTask() + c.getPendingTasks();
            int completed = c.getCompleteTask();
            int pending = c.getPendingTasks();

            double productivity = (total == 0) ? 0 : (completed * 100.0 / total);

            double partialGrade = calculateCourseGrade(c);

            VBox card = ProductivityCardFactory.create(
                    name,
                    total,
                    completed,
                    pending,
                    productivity,
                    partialGrade
            );

            coursesStatsBox.getChildren().add(card);
        }
    }

    private double calculateCourseGrade(Course course) {

        double grade = 0;
        Task t = course.getHead();

        while (t != null) {
            grade += t.getRating() * t.getWeith();  // weight ya viene en 0–1?
            t = t.next;
        }

        return grade;
    }
}
