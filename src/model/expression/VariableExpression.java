package model.expression;

import model.ADTs.ADTDictionary;
import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTHeapInterface;
import model.exceptions.InterpreterException;
import model.type.Type;
import model.value.Value;

public class VariableExpression implements Expression{
    public final String varName;
    public VariableExpression(String id){
        this.varName = id;
    }
    @Override
    public Value evaluate(ADTDictionaryInterface<String,Value> symbolTable, ADTHeapInterface<Value> Heap){
        if(!symbolTable.isDefined(varName))
            throw new ArithmeticException("Missing variable name");
        return symbolTable.lookup(varName);
    }
    @Override
    public String toString(){
        return this.varName;
    }
    @Override
    public Expression deepCopy() {
        return new VariableExpression(this.varName);
    }
    @Override
    public Type typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        return table.lookup(varName);
    }
}
