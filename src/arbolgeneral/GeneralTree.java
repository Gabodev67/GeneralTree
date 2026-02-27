
package arbolgeneral;



public class GeneralTree<E> {

    private Node<E> root;

    public GeneralTree(Node<E> root) {
        this.root = root;
    }

    public GeneralTree() {
        this.root = null;
    }

    
    public Node<E> buscarNodo(E info) {
        if (root == null) return null;
        
        
        linkedQue<Node<E>> colaHijos = new linkedQue<>();
        colaHijos.add(root);
        
        while (!colaHijos.isEmpty()) {
            Node<E> nodoTemporal = colaHijos.Poll(); 
            
            if (nodoTemporal.getInfo().equals(info)) {
                return nodoTemporal;
            }
            
           
            LinkedList<Node<E>> listaHijos = nodoTemporal.getChildren();
            for (int i = 0; i < listaHijos.size(); i++) {
                colaHijos.add(listaHijos.get(i));
            }
        }
        return null;
    }

    public Node<E> buscarNodoRecursivo(E info) {
        return buscarNodoRecursivo(root, info);
    }

    private Node<E> buscarNodoRecursivo(Node<E> nodo, E info) {
        if (nodo == null) return null;
        if (nodo.getInfo().equals(info)) return nodo;

        LinkedList<Node<E>> hijos = nodo.getChildren();
        for (int i = 0; i < hijos.size(); i++) {
            Node<E> resultado = buscarNodoRecursivo(hijos.get(i), info);
            if (resultado != null) return resultado;
        }
        return null;
    }

   
    public void addNodo(E info, E padre) {
        if (root == null) {
            root = new Node<>(info);
            return;
        }
        
        Node<E> nodoPadre = buscarNodo(padre);
        if (nodoPadre != null) {
            Node<E> nuevo = new Node<>(info);
            nodoPadre.getChildren().add(nuevo);
        } else {
            System.out.println("Error: El padre '" + padre + "' no existe.");
        }
    }

   
    public boolean eliminarNodo(E info) {
        if (root == null) return false;
        
        if (root.getInfo().equals(info)) {
            root = null;
            return true;
        }

        linkedQue<Node<E>> cola = new linkedQue<>();
        cola.add(root);

        while (!cola.isEmpty()) {
            Node<E> nodoActual = cola.Poll();
            LinkedList<Node<E>> hijosActuales = nodoActual.getChildren();
            
           
            for (int i = 0; i < hijosActuales.size(); i++) {
                if (hijosActuales.get(i).getInfo().equals(info)) {
                    hijosActuales.remove(i);
                    return true;
                }
                
                cola.add(hijosActuales.get(i));
            }
        }
        return false;
    }

    
    public boolean eliminarNodoRecursivo(E info) {
        if (root == null) return false;
        if (root.getInfo().equals(info)) {
            root = null;
            return true;
        }
        return eliminarNodoRecursivo(root, info);
    }

    private boolean eliminarNodoRecursivo(Node<E> nodo, E info) {
        LinkedList<Node<E>> hijos = nodo.getChildren();

        for (int i = 0; i < hijos.size(); i++) {
            Node<E> hijo = hijos.get(i);

            if (hijo.getInfo().equals(info)) {
                hijos.remove(i);
                return true;
            }

            if (eliminarNodoRecursivo(hijo, info)) {
                return true;
            }
        }
        return false;
    }

  
    public int obtenerGrado(E info) {
        Node<E> nodo = buscarNodo(info);
        return (nodo == null) ? -1 : nodo.getChildren().size();
    }

    public LinkedList<E> obtenerNodosHojas() {
        LinkedList<E> hojas = new LinkedList<>();
        if (root != null) {
            obtenerNodosHojas(root, hojas);
        }
        return hojas;
    }

    private void obtenerNodosHojas(Node<E> nodo, LinkedList<E> hojas) {
        if (nodo.getChildren().isEmpty()) {
            hojas.add(nodo.getInfo());
        } else {
            LinkedList<Node<E>> hijos = nodo.getChildren();
            for (int i = 0; i < hijos.size(); i++) {
                obtenerNodosHojas(hijos.get(i), hojas);
            }
        }
    }
}