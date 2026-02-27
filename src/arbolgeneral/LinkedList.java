
package arbolgeneral;

public class LinkedList<E> implements List<E> {
  
    private Node<E> first;
    private int size;

    public LinkedList() {
        this.first = null; 
        this.size = 0;
    }

    @Override
    public void add(E e) {
        if (e == null) {
            throw new IllegalArgumentException("No se permiten elementos nulos.");
        }

        Node<E> nuevoNodo = new Node<>(e);

        if (first == null) {
            first = nuevoNodo;
        } else {
            Node<E> actual = first;
            while (actual.getNext() != null) {
                actual = actual.getNext();
            }
            actual.setNext(nuevoNodo);
        }
        size++;
    }

    @Override
    public void add(E e, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }

        Node<E> nuevoNodo = new Node<>(e);

        if (index == 0) {
            nuevoNodo.setNext(first);
            first = nuevoNodo;
        } else {
            Node<E> actual = first;
            for (int i = 0; i < index - 1; i++) {
                actual = actual.getNext();
            }
            nuevoNodo.setNext(actual.getNext());
            actual.setNext(nuevoNodo);
        }
        size++;
    }

    @Override
    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }

        Node<E> eliminado;
        if (index == 0) {
            eliminado = first;
            first = first.getNext();
        } else {
            Node<E> actual = first;
            for (int i = 0; i < index - 1; i++) {
                actual = actual.getNext();
            }
            eliminado = actual.getNext();
            actual.setNext(eliminado.getNext());
        }
        size--;
        return eliminado.getInfo();
    }

    @Override
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }

        Node<E> actual = first;
        for (int i = 0; i < index; i++) {
            actual = actual.getNext();
        }
        return actual.getInfo();
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        first = null;
        size = 0;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    public boolean contains(E e) {
        Node<E> actual = first;
        while (actual != null) {
            if (actual.getInfo().equals(e)) {
                return true;
            }
            actual = actual.getNext();
        }
        return false;
    }

    @Override
    public void mostrar() {
        System.out.print("[");
        Node<E> actual = first;
        while (actual != null) {
            System.out.print(actual.getInfo());
            actual = actual.getNext();
            if (actual != null) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}