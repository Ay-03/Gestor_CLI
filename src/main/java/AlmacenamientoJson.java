import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class AlmacenamientoJson implements InterfazAlmacenamiento{
    private final String path;
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public AlmacenamientoJson(String path) {
        this.path = path;
    }

    @Override
    public List<Tarea> load() {
        File file = new File(path);
        if (!file.exists()) return new ArrayList<>();
        try (Reader r = new FileReader(file)) {
            Type listType = new TypeToken<List<Tarea>>(){}.getType();
            List<Tarea> tareas = gson.fromJson(r, listType);
            return tareas != null ? tareas : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    @Override
    public void save(List<Tarea> tasks) {
        try (Writer w = new FileWriter(path)) {
            gson.toJson(tasks, w);
        } catch (IOException e) {
            System.err.println("Error al guardar: " + e.getMessage());
        }
    }
}
