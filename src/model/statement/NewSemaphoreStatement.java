package model.statement;

import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTHeapInterface;
import model.ProgramState;
import model.Triplet;
import model.exceptions.InterpreterException;
import model.exceptions.StatementException;
import model.expression.Expression;
import model.type.IntType;
import model.type.Type;
import model.value.IntValue;
import model.value.Value;

import java.util.LinkedList;

public class NewSemaphoreStatement implements Statement{
    private final String var;
    private final Expression exp1;
    private final Expression exp2;

    public NewSemaphoreStatement(String var, Expression exp1, Expression exp2) {
        this.var = var;
        this.exp1 = exp1;
        this.exp2 = exp2;
    }

    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        ADTDictionaryInterface<String, Value> symTable = state.getSymbolTable();
        ADTHeapInterface<Value> heap = state.getHeap();


        Value exp1Val = this.exp1.evaluate(symTable, heap);
        Value exp2Val = this.exp2.evaluate(symTable, heap);

        if(!exp1Val.getType().equals(new IntType()) || !exp2Val.getType().equals(new IntType()))
            throw new StatementException("Values of expressions are not int");

        if(!symTable.isDefined(this.var))
            throw  new StatementException("Variable not defined");

        Value varVal = symTable.lookup(this.var);
        if(!varVal.getType().equals(new IntType()))
            throw new StatementException("Variable not int");

        int exp1Int = ((IntValue) exp1Val).getValue();
        int exp2Int = ((IntValue) exp2Val).getValue();
        int newFreeLocation = state.getToySemaphoreTable().allocate(new Triplet(exp1Int, new LinkedList<>(), exp2Int));
        symTable.update(this.var, new IntValue(newFreeLocation));

        state.setSymbolTable(symTable);
        return null;
    }

    @Override
    public Statement deepCopy() {
        return new NewSemaphoreStatement(this.var, this.exp1, this.exp2);
    }

    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        return table;
    }

    @Override
    public String toString() {
        return "newToySemaphore (" + this.var + ", " + this.exp1.toString() + ", " + this.exp2.toString() + ")";
    }
}
