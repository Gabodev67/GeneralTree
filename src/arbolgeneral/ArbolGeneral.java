package arbolgeneral;

public class ArbolGeneral {

    public static void main(String[] args) {
        GeneralTree<String> arbol = new GeneralTree<>();
        arbol.addNodo("A", null);

        System.out.println("Insertando nodos...");
        arbol.addNodo("B", "A");
        arbol.addNodo("C", "A");
        arbol.addNodo("D", "B");
        arbol.addNodo("E", "B");
        arbol.addNodo("F", "C");
        System.out.println("");

        System.out.println("Buscando nodo 'E'");
        Node<String> nodoEncontrado = arbol.buscarNodo("E");
        if (nodoEncontrado != null) {
            System.out.println("Nodo 'E' encontrado.");
        } else {
            System.out.println("Nodo 'E' no encontrado.");
        }
        System.out.println("");

        System.out.println("Obteniendo grado del nodo 'B'");
        System.out.println("Grado de 'B': " + arbol.obtenerGrado("B"));
        System.out.println("");

        System.out.println("Obteniendo nodos hojas");
        LinkedList<String> hojas = arbol.obtenerNodosHojas();
        System.out.print("Nodos hojas: ");
        hojas.mostrar();
        System.out.println("");

        System.out.println("Eliminando nodo 'B'");
        boolean eliminado = arbol.eliminarNodo("B");
        if (eliminado) {
            System.out.println("Nodo 'B' eliminado correctamente.");
        } else {
            System.out.println("No se pudo eliminar el nodo 'B'.");
        }
        System.out.println("");

        System.out.println("Nodos hojas despues de la eliminacion:");
        hojas = arbol.obtenerNodosHojas();
        System.out.print("Nodos hojas: ");
        hojas.mostrar();
    }
}