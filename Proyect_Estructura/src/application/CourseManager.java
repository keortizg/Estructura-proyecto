package application;

import java.time.LocalDate;
import java.util.HashMap;

public class CourseManager {

    private static CourseManager instance;

    private HashMap<String, Course> courses;

    private CourseManager() {
        courses = new HashMap<>();
    }

    public static CourseManager getInstance() {
        if (instance == null) {
            instance = new CourseManager();
        }
        return instance;
    }

    public void addCourse(Course c) {
        courses.put(c.getName(), c);
    }

    public HashMap<String, Course> getCourses() {
        return courses;
    }
    
    public void loadFromSave(SaveData data) {
        for (Course c : data.courses) {
            courses.put(c.getName(), c);
        }
    }

    public SaveData toSaveFormat() {
        SaveData data = new SaveData();

        data.settings = new Settings();
        data.courses.addAll(courses.values());

        return data;
    }
    public void autoCompleteExpiredTasks() {
        LocalDate today = LocalDate.now();

        for (Course c : courses.values()) {
            Task t = c.getHead();

            while (t != null) {
                LocalDate taskDate = LocalDate.parse(t.getDate());

                if (!t.isStatus() && taskDate.isBefore(today)) {
                    t.setStatus(true);       // marcar como completada
                    c.calculateRating();     // actualizar calificación del curso
                }

                t = t.next;
            }
        }

        toSaveFormat(); // si tienes persistencia
    }

}