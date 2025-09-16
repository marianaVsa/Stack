import java.util.Stack;

class Accion {
    int id;
    String accion;

    public Accion(int id, String accion) {
        this.id = id;
        this.accion = accion;
    }

    @Override
    public String toString() {
        return id + " - " + accion;
    }
}

public class EditorTexto {
    public static void main(String[] args) {
        Stack<Accion> historial = new Stack<>();

        historial.push(new Accion(1, "Escribir título"));
        historial.push(new Accion(2, "Escribir párrafo"));
        historial.push(new Accion(3, "Borrar párrafo"));

        System.out.println("Acciones en la pila: " + historial);

        Accion ultima = historial.pop();
        System.out.println("\nSe deshizo la acción: " + ultima);

        System.out.println("Si vuelves a deshacer, se desharía: " + historial.peek());

        System.out.println("\nAcciones restantes en la pila:");
        for (Accion a : historial) {
            System.out.println(a);
        }
    }
}