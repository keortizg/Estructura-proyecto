package application;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SaveData implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
    public Settings settings = new Settings();
    public List<Course> courses = new ArrayList<>();
}

class Settings implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
    public String theme = "dark";
    public String accentColor = "#BE1313";
    public Settings() {}
}


class SaveManager {

	 private static final String FILE_PATH = "saveData.dat";

	    public static void save(SaveData data) {
	        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
	            oos.writeObject(data);
	            System.out.println("Datos guardados correctamente.");
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    public static SaveData load() {
	        File archivo = new File(FILE_PATH);

	        if (!archivo.exists()) {
	            System.out.println("No existe archivo de guardado. Se creará uno nuevo.");
	            return new SaveData(); // archivo nuevo
	        }

	        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
	            return (SaveData) ois.readObject();
	        } catch (Exception e) {
	            e.printStackTrace();
	            return new SaveData();
	        }
	    }
	}