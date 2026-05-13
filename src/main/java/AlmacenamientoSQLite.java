import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlmacenamientoSQLite implements InterfazAlmacenamiento{
    private final Connection conn;

    public AlmacenamientoSQLite(String path) throws SQLException {
        conn = DriverManager.getConnection("jdbc:sqlite:" + path);
        conn.createStatement().execute("""
            CREATE TABLE IF NOT EXISTS tasks (
                id    INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT    NOT NULL,
                done  INTEGER DEFAULT 0
            )
        """);
    }

    @Override
    public List<Tarea> load() {
        List<Tarea> tasks = new ArrayList<>();
        try (ResultSet rs = conn.createStatement()
                .executeQuery("SELECT id, title, done FROM tasks")) {
            while (rs.next()) {
                Tarea t = new Tarea(rs.getInt("id"), rs.getString("title"));
                t.setDone(rs.getInt("done") == 1);
                tasks.add(t);
            }
        } catch (SQLException e) {
            System.err.println("Error al leer: " + e.getMessage());
        }
        return tasks;
    }

    @Override
    public void save(List<Tarea> tasks) {
        // En SQLite las operaciones son directas (add/done/delete)
        // Este método se mantiene para cumplir la interfaz
    }

    public void addTask(String title) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO tasks (title) VALUES (?)");
        ps.setString(1, title);
        ps.executeUpdate();
    }

    public void markDone(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
                "UPDATE tasks SET done=1 WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    public void deleteTask(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM tasks WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
