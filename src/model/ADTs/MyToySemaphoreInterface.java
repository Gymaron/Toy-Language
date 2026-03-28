package model.ADTs;

import java.util.Collection;
import java.util.Map;

public interface MyToySemaphoreInterface <T>{
    public int allocate(T value);
    public T get(int address);
    public void put(int address, T value);
    public boolean exists(int address);

    public Map<Integer, T> getHeap();
}
