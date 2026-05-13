import java.util.List;

public class GestorTareas {
    private final InterfazAlmacenamiento storage;
    private List<Tarea> tasks;

    public GestorTareas(InterfazAlmacenamiento storage) {
        this.storage = storage;
        this.tasks = storage.load();
    }

    public void add(String title) {
        int nextId = tasks.stream().mapToInt(Tarea::getId).max().orElse(0) + 1;
        Tarea t = new Tarea(nextId, title);
        tasks.add(t);
        storage.save(tasks);

        // Si es SQLite, usamos el método directo
        if (storage instanceof AlmacenamientoSQLite s) {
            try { s.addTask(title); } catch (Exception e) { /* ya guardado */ }
        }
        System.out.println("Tarea añadida: " + title);
    }

    public void list() {
        tasks = storage.load(); // refrescar
        if (tasks.isEmpty()) {
            System.out.println("No hay tareas.");
            return;
        }
        tasks.forEach(System.out::println);
    }

    public void done(int id) {
        if (storage instanceof AlmacenamientoSQLite s) {
            try { s.markDone(id); } catch (Exception e) {
                System.err.println("Error: " + e.getMessage()); return;
            }
        } else {
            tasks.stream().filter(t -> t.getId() == id)
                    .findFirst().ifPresent(t -> t.setDone(true));
            storage.save(tasks);
        }
        System.out.println("Tarea " + id + " completada.");
    }

    public void delete(int id) {
        if (storage instanceof AlmacenamientoSQLite s) {
            try { s.deleteTask(id); } catch (Exception e) {
                System.err.println("Error: " + e.getMessage()); return;
            }
        } else {
            tasks.removeIf(t -> t.getId() == id);
            storage.save(tasks);
        }
        System.out.println("Tarea " + id + " eliminada.");
    }
}
