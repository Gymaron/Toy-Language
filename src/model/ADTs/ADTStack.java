package model.ADTs;

import model.exceptions.AdtException;

import java.util.Stack;

public class ADTStack<T> implements ADTStackInterface<T>{
    private final Stack<T> stack;

    public ADTStack() {
        this.stack = new Stack<>();
    }

    @Override
    public T pop() throws AdtException {
        try{
            return this.stack.pop();
        }
        catch (Exception e) {
            throw new AdtException("Stack is empty");
        }
    }

    @Override
    public void push(T val) {
        this.stack.push(val);
    }

    @Override
    public boolean isEmpty() {
        return this.stack.isEmpty();
    }

    @Override
    public int size() {
        return this.stack.size();
    }

    @Override
    public T top() throws AdtException {
        try {
            return this.stack.peek();
        }
        catch (Exception e) {
            throw new AdtException("Can't extract the top from an empty stack");
        }
    }

    @Override
    public String toString() {
        return this.stack.toString();
    }
}