package model.statement;

import model.exceptions.InterpreterException;
import model.exceptions.StatementException;
import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTHeapInterface;
import model.exceptions.TypeException;
import model.expression.Expression;
import model.ProgramState;
import model.type.RefType;
import model.type.Type;
import model.value.RefValue;
import model.value.Value;

public class HeapAllocationStatement implements Statement{
    String varName;
    Expression expression;

    public HeapAllocationStatement(String varName, Expression expression) {
        this.varName = varName;
        this.expression = expression;
    }

    @Override
    public String toString() {
        return "new(" + this.varName + ',' + this.expression.toString() + ')';
    }

    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        ADTDictionaryInterface<String, Value> symbolTable = state.getSymbolTable();
        ADTHeapInterface<Value> heap = state.getHeap();

        if (!symbolTable.isDefined(this.varName))
            throw new StatementException("Variable " + this.varName + " is not defined in symbolTable!");
        Value tableVal = symbolTable.lookup(this.varName);
        if (!(tableVal.getType() instanceof RefType))
            throw new StatementException("The value from SymbolTable doesn't have the type RefType!");

        Value newValue = this.expression.evaluate(symbolTable, heap);
        if(!(newValue.getType().equals(((RefType) tableVal.getType()).getInner())))
            throw new StatementException("New expression's value type is not the same as the variable");

        int addr = heap.allocate(newValue);
        symbolTable.update(this.varName, new RefValue(addr, newValue.getType()));

        state.setSymbolTable(symbolTable);
        state.setHeap(heap);
        return state;
    }

    @Override
    public Statement deepCopy() {
        return new HeapAllocationStatement(this.varName, this.expression);
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        Type variableType = table.lookup(this.varName);
        Type expressionType = this.expression.typecheck(table);
        if (variableType.equals(new RefType(expressionType))) {
            return table;
        } else {
            throw new TypeException("Different types on heap allocation");
        }
    }
}
