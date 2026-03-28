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

public class HeapWritingStatement implements Statement{
    private final String varName;
    private final Expression expression;

    public HeapWritingStatement(String varName, Expression expression) {
        this.varName = varName;
        this.expression = expression;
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

        int refAddress = ((RefValue)tableVal).getAddress();
        if (!heap.exists(refAddress))
            throw new StatementException("Value does not exist on heap");

        Value valExpr = this.expression.evaluate(symbolTable, heap);
        if(!valExpr.getType().equals(heap.get(refAddress).getType()))
            throw new StatementException("Expression not of variable type");

        heap.put(refAddress, valExpr);
        state.setSymbolTable(symbolTable);
        state.setHeap(heap);
        return state;
    }

    @Override
    public String toString() {
        return "writeHeap(" + this.varName + ", " + this.expression.toString() + ")";
    }

    @Override
    public Statement deepCopy() {
        return new HeapWritingStatement(this.varName, this.expression);
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        Type expressionType = expression.typecheck(table);
        Type variableType = table.lookup(this.varName);
        if (variableType instanceof RefType) {
            RefType referenceType = (RefType) variableType;
            if (expressionType.equals(referenceType.getInner())) {
                return table;
            } else {
                throw new TypeException("Not the same type on heap modification");
            }
        } else {
            throw new TypeException("Variable not of reference type");
        }
    }
}
