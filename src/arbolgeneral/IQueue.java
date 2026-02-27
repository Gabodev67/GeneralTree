
package arbolgeneral;

public interface IQueue <E>{
    void add(E item);
    E peek();
    E Poll();
    boolean isEmpty();
    public int size();
}
