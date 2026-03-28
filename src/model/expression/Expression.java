package model.expression;

import model.ADTs.ADTDictionary;
import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTHeapInterface;
import model.exceptions.InterpreterException;
import model.type.Type;
import model.value.Value;

public interface Expression {
    Value evaluate(ADTDictionaryInterface<String, Value> SymbolTable, ADTHeapInterface<Value> Heap) throws InterpreterException;
    public Expression deepCopy();
    Type typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException;
}
