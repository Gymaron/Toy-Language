package model.value;

import model.type.BoolType;
import model.type.Type;

public class BoolValue implements Value{
    private final boolean value;

    public BoolValue(boolean value) {
        this.value = value;
    }

    public boolean getValue() {
        return this.value;
    }

    @Override
    public String toString(){
        return Boolean.toString(this.value);
    }

    @Override
    public Type getType() {
        return new BoolType();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BoolValue)) return false;
        BoolValue a = (BoolValue) o;
        return this.value == a.value;
    }
    public Value deepCopy() {
        return new BoolValue(this.value);
    }

}
