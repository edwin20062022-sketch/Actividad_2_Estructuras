import java.util.Scanner;


// Clase Nodo

class Node {
    Object dato;
    Node siguiente;

    public Node(Object dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}


// Clase Lista Enlazada

class LinkedList {
    private Node cabeza;
    private int tamaño;

    public LinkedList() {
        cabeza = null;
        tamaño = 0;
    }

    public void insertarAlInicio(Object dato) {
        Node nuevo = new Node(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        tamaño++;
    }

    public void insertarAlFinal(Object dato) {
        Node nuevo = new Node(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Node actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamaño++;
    }

    public Object eliminarCabeza() {
        if (cabeza == null) return null;
        Object dato = cabeza.dato;
        cabeza = cabeza.siguiente;
        tamaño--;
        return dato;
    }

    public Object eliminarUltimo() {
        if (cabeza == null) return null;
        if (cabeza.siguiente == null) {
            Object dato = cabeza.dato;
            cabeza = null;
            tamaño--;
            return dato;
        }
        Node actual = cabeza;
        while (actual.siguiente.siguiente != null) {
            actual = actual.siguiente;
        }
        Object dato = actual.siguiente.dato;
        actual.siguiente = null;
        tamaño--;
        return dato;
    }

    public boolean eliminarDato(Object dato) {
        if (cabeza == null) return false;
        if (cabeza.dato.equals(dato)) {
            cabeza = cabeza.siguiente;
            tamaño--;
            return true;
        }
        Node actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.dato.equals(dato)) {
                actual.siguiente = actual.siguiente.siguiente;
                tamaño--;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    public Object obtenerCabeza() {
        return (cabeza != null) ? cabeza.dato : null;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void mostrar() {
        Node actual = cabeza;
        int contador = 1;
        while (actual != null) {
            System.out.println(contador + ". " + actual.dato);
            actual = actual.siguiente;
            contador++;
        }
        if (contador == 1) System.out.println("Lista vacía");
    }

    public void mostrarEnLinea() {
        Node actual = cabeza;
        while (actual != null) {
            System.out.print(actual.dato);
            actual = actual.siguiente;
            if (actual != null) System.out.print(" -> ");
        }
        if (cabeza == null) System.out.print("Lista vacía");
        System.out.println();
    }

    public boolean contiene(Object dato) {
        Node actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato)) return true;
            actual = actual.siguiente;
        }
        return false;
    }
}


// Clase Pila

class Pila {
    private LinkedList lista;

    public Pila() {
        lista = new LinkedList();
    }

    public void push(Object dato) {
        lista.insertarAlInicio(dato);
    }

    public Object pop() {
        return lista.eliminarCabeza();
    }

    public Object peek() {
        return lista.obtenerCabeza();
    }

    public boolean estaVacia() {
        return lista.estaVacia();
    }

    public void mostrar() {
        lista.mostrar();
    }
}


// Clase Cola

class Cola {
    private LinkedList lista;

    public Cola() {
        lista = new LinkedList();
    }

    public void enqueue(Object dato) {
        lista.insertarAlFinal(dato);
    }

    public Object dequeue() {
        return lista.eliminarCabeza();
    }

    public void eliminar(Object dato) {
        lista.eliminarDato(dato);
    }

    public void mostrar() {
        lista.mostrarEnLinea();
    }
}


// Clase Navegador (MAIN)

public class Navegador {
    private static Scanner scanner = new Scanner(System.in);
    private Pila historial;    // PILA LIFO
    private Pila papelera;     // PILA para poder usar CTRL Z
    private Cola cola;         // COLA FIFO

    public Navegador() {
        historial = new Pila();
        papelera = new Pila();
        cola = new Cola();
    }

    private void abrirPagina() {
        System.out.print("Ingrese URL de la página: ");
        String url = scanner.nextLine();
        historial.push(url);
        cola.enqueue(url);
        System.out.println("Página abierta: " + url);
    }

    private void listarPaginas() {
        System.out.println("\nHistorial de páginas abiertas (PILA):");
        historial.mostrar();
    }

    private void eliminarUltimaPagina() {
        if (historial.estaVacia()) {
            System.out.println("No hay páginas para eliminar.");
            return;
        }
        Object pagina = historial.pop();
        papelera.push(pagina);
        cola.eliminar(pagina);
        System.out.println("Página eliminada: " + pagina);
    }

    private void deshacerCtrlZ() {
        if (papelera.estaVacia()) {
            System.out.println("No hay páginas para recuperar.");
            return;
        }
        Object pagina = papelera.pop();
        historial.push(pagina);
        cola.enqueue(pagina);
        System.out.println("Página recuperada (CTRL Z): " + pagina);
    }

    private void mostrarCola() {
        System.out.println("\nCola de procesamiento de páginas:");
        cola.mostrar();
    }

    public void menu() {
        int opcion;
        do {
            System.out.println("\n===== NAVEGADOR SIMULADO =====");
            System.out.println("1. Abrir página");
            System.out.println("2. Listar historial (PILA)");
            System.out.println("3. Eliminar última página");
            System.out.println("4. Deshacer (CTRL Z)");
            System.out.println("5. Mostrar COLA de páginas");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1: abrirPagina(); break;
                case 2: listarPaginas(); break;
                case 3: eliminarUltimaPagina(); break;
                case 4: deshacerCtrlZ(); break;
                case 5: mostrarCola(); break;
                case 6: System.out.println("Saliendo del navegador..."); break;
                default: System.out.println("Opción inválida."); break;
            }
        } while (opcion != 6);
    }

    
    // Clase MAIN
    
    public static void main(String[] args) {
        Navegador nav = new Navegador();
        nav.menu();
    }
}
