package model.ADTs;
import model.exceptions.AdtException;
public interface ADTStackInterface<T> {
    T pop() throws AdtException;
    void push(T val);
    boolean isEmpty();
    int size();
    T top() throws AdtException;
}
