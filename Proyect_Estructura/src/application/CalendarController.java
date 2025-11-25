package application;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class CalendarController {

	@FXML
	private GridPane calendarGrid;

	@FXML
	private Label monthLabel;

	@FXML
	private Pane prevMonth;

	@FXML
	private Pane nextMonth;

	private YearMonth currentMonth;
	private Course currentCourse;

	private Map<VBox, LocalDate> cellDateMap = new HashMap<>();

	@FXML
	public void initialize() {
		currentMonth = YearMonth.now();

		prevMonth.setOnMouseClicked(e -> goToPreviousMonth());
		nextMonth.setOnMouseClicked(e -> goToNextMonth());

		buildCalendar(currentMonth);
	}

	public void loadCourse(Course course) {
		this.currentCourse = course;
		buildCalendar(currentMonth);
	}

	private void goToPreviousMonth() {
		currentMonth = currentMonth.minusMonths(1);
		buildCalendar(currentMonth);
	}

	private void goToNextMonth() {
		currentMonth = currentMonth.plusMonths(1);
		buildCalendar(currentMonth);
	}

	public void buildCalendar(YearMonth month) {

		calendarGrid.getChildren().clear();
		cellDateMap.clear();

		// Nombre del mes capitalizado
		String monthName = month.getMonth().toString().toLowerCase();
		monthName = monthName.substring(0, 1).toUpperCase() + monthName.substring(1);
		monthLabel.setText(monthName + " " + month.getYear());

		// Encabezados
		String[] days = { "LUN", "MAR", "MIÉ", "JUE", "VIE", "SÁB", "DOM" };

		for (int i = 0; i < 7; i++) {
			Label header = new Label(days[i]);
			header.getStyleClass().add("calendar-header");
			calendarGrid.add(header, i, 0);
		}

		LocalDate first = month.atDay(1);
		int startCol = (first.getDayOfWeek().getValue() % 7);
		if (startCol == 0)
			startCol = 6; // domingo → último

		int row = 1;
		int col = startCol;

		for (int day = 1; day <= month.lengthOfMonth(); day++) {

			LocalDate date = month.atDay(day);

			VBox cell = createCell(date);

			calendarGrid.add(cell, col, row);

			col++;
			if (col > 6) {
				col = 0;
				row++;
			}
		}
	}

	private VBox createCell(LocalDate date) {
	    VBox cell = new VBox();
	    cell.getStyleClass().add("calendar-cell");
	    cell.setSpacing(3);

	    Label dayNumber = new Label(String.valueOf(date.getDayOfMonth()));
	    dayNumber.getStyleClass().add("day-number");
	    cell.getChildren().add(dayNumber);

	    cellDateMap.put(cell, date);

	    cell.setOnMouseClicked(e -> openDay(date));

	    loadTasksIntoCell(cell, date);

	    return cell;
	}

	private void loadTasksIntoCell(VBox cell, LocalDate date) {

	    for (Course c : CourseManager.getInstance().getCourses().values()) {

	        Task t = c.getHead();

	        while (t != null) {

	            if (t.getDate().equals(date.toString())) {

	                Label taskLabel = new Label("• " + t.getName() + " (" + c.getName() + ")");
	                taskLabel.getStyleClass().add(t.isStatus() ? "task-done" : "task-pending");

	                cell.getChildren().add(taskLabel);
	            }

	            t = t.next;
	        }
	    }
	}

	private void openDay(LocalDate date) {

	    StringBuilder tasksOfDay = new StringBuilder();

	    for (Course c : CourseManager.getInstance().getCourses().values()) {

	        Task t = c.getHead();

	        while (t != null) {

	            if (t.getDate().equals(date.toString())) {
	                tasksOfDay.append("• ").append(t.getName())
	                          .append(" (").append(c.getName()).append(")");

	                if (t.isStatus())
	                    tasksOfDay.append(" ✔");

	                tasksOfDay.append("\n");
	            }

	            t = t.next;
	        }
	    }

	    if (tasksOfDay.length() == 0) {
	        CustomAlert.show(Alert.AlertType.INFORMATION, "Sin tareas", "No hay tareas para este día.");
	    } else {
	        CustomAlert.show(Alert.AlertType.INFORMATION, "Tareas del " + date, tasksOfDay.toString());
	    }
	}
}
