public class Tarea {
    private int id;
    private String title;
    private boolean done;

    public Tarea(int id, String title) {
        this.id = id;
        this.title = title;
        this.done = false;
    }

    public int getId()        { return id; }
    public String getTitle()  { return title; }
    public boolean isDone()   { return done; }
    public void setDone(boolean done) { this.done = done; }

    @Override
    public String toString() {
        String estado = done ? "[✓]" : "[ ]";
        return estado + " " + id + ". " + title;
    }
}
