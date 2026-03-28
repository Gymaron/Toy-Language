package model.ADTs;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class ADTHeap<T> implements ADTHeapInterface<T>{
    AtomicInteger freeLocation;
    Map<Integer, T> heap;

    public ADTHeap() {
        this.heap = new HashMap<>();
        this.freeLocation = new AtomicInteger(0);

    }

    @Override
    public int allocate(T value) {
        this.heap.put(this.freeLocation.incrementAndGet(), value);
        return this.freeLocation.get();
    }

    @Override
    public T deallocate(int address) {
        return this.heap.remove(address);
    }

    @Override
    public T get(int address) {
        return this.heap.get(address);
    }

    @Override
    public void put(int address, T value) {
        this.heap.put(address, value);
    }

    @Override
    public boolean exists(int address) {
        return this.heap.containsKey(address);
    }

    @Override
    public Map<Integer, T> getHeap() {
        return this.heap;
    }

    @Override
    public void setHeap(Map<Integer, T> map) {
        this.heap = map;
    }

    @Override
    public String toString() {
        return this.heap.toString();
    }
    @Override
    public Collection<T> valuesAsCollection() {
        return this.heap.values();
    }
}
