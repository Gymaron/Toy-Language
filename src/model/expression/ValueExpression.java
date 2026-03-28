package model.expression;

import model.ADTs.ADTDictionary;
import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTHeapInterface;
import model.exceptions.InterpreterException;
import model.type.Type;
import model.value.Value;

public class ValueExpression implements Expression{
    public Value value;
    public ValueExpression(Value value){
        this.value = value;
    }
    @Override
    public Value evaluate(ADTDictionaryInterface<String,Value> symbolTable, ADTHeapInterface<Value> Heap) throws InterpreterException {
        return this.value;
    }
    @Override
    public String toString() {
        return this.value.toString();
    }
    @Override
    public Expression deepCopy() {
        return new ValueExpression(value.deepCopy());
    }
    @Override
    public Type typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        return this.value.getType();
    }
}
