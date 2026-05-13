import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        // Decisión del programador: cambiar aquí si se quiere SQLite
        AlmacenamientoJson storage = new AlmacenamientoJson("tasks.json");
        // AlmacenamientoSQLite storage = new AlmacenamientoSQLite("tasks.db");

        GestorTareas tm = new GestorTareas(storage);
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Gestor de Tareas ===");

        System.out.println("\n1. Ver tareas");
        System.out.println("2. Añadir tarea");
        System.out.println("3. Marcar como completada");
        System.out.println("4. Eliminar tarea");
        System.out.println("5. Salir");

        while (true) {

            System.out.print("\nElige una opción: ");

            String opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1" -> tm.list();

                case "2" -> {
                    System.out.print("Título de la tarea: ");
                    String titulo = scanner.nextLine().trim();
                    if (!titulo.isEmpty()) {
                        tm.add(titulo);
                    } else {
                        System.out.println("El título no puede estar vacío.");
                    }
                }

                case "3" -> {
                    System.out.print("ID de la tarea a completar: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        tm.done(id);
                    } catch (NumberFormatException e) {
                        System.out.println("ID inválido, escribe un número.");
                    }
                }

                case "4" -> {
                    System.out.print("ID de la tarea a eliminar: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        tm.delete(id);
                    } catch (NumberFormatException e) {
                        System.out.println("ID inválido, escribe un número.");
                    }
                }

                case "5" -> {
                    System.out.println("¡Hasta luego!");
                    scanner.close();
                    return;
                }

                default -> System.out.println("Opción no válida. Elige entre 1 y 5.");
            }
        }
    }
}