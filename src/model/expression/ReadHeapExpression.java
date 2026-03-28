package model.expression;

import model.exceptions.InterpreterException;
import model.exceptions.StatementException;
import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTHeapInterface;
import model.exceptions.TypeException;
import model.type.RefType;
import model.type.Type;
import model.value.RefValue;
import model.value.Value;

public class ReadHeapExpression implements Expression{
    private final Expression expression;

    public ReadHeapExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public Value evaluate(ADTDictionaryInterface<String, Value> SymbolTable, ADTHeapInterface<Value> Heap) throws InterpreterException {
        Value val = expression.evaluate(SymbolTable, Heap);
        if (!(val instanceof RefValue))
            throw new StatementException("Expression not of reference type!");

        RefValue refVal = (RefValue) val;
        int address = refVal.getAddress();
        if (!Heap.exists(address))
            throw new StatementException("Not allocated on heap");

        return Heap.get(address);
    }

    @Override
    public String toString() {
        return "readHeap(" + expression.toString() + ")";
    }

    @Override
    public Expression deepCopy() {
        return new ReadHeapExpression(this.expression);
    }
    @Override
    public Type typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        Type type = this.expression.typecheck(table);
        if (type instanceof RefType) {
            RefType referenceType = (RefType) type;
            return referenceType.getInner();
        } else {
            throw new TypeException("Expression not of reference type");
        }
    }
}
