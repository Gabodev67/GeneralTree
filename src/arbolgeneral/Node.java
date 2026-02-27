package arbolgeneral;



public class Node<E> {

    private E info;
    private LinkedList<Node<E>> children; 
    protected Node<E> next;

    public Node(E info) {
        this.info = info;
        this.children = new LinkedList<>(); 
        this.next = null;
    }

    public Node(E info, LinkedList<Node<E>> children, Node<E> next) {
        this.info = info;
        this.children = children;
        this.next = next;
    }

    public E getInfo() {
        return info;
    }

    public void setInfo(E info) {
        this.info = info;
    }

    public LinkedList<Node<E>> getChildren() {
        return children;
    }

    public void setChildren(LinkedList<Node<E>> children) {
        this.children = children;
    }

    public Node<E> getNext() {
        return next;
    }

    public void setNext(Node<E> next) {
        this.next = next;
    }
}