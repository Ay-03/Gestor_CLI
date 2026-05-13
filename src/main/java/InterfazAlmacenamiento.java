import java.util.List;

public interface InterfazAlmacenamiento {
    List<Tarea> load();
    void save(List<Tarea> tasks);
}
