package model.statement;

import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTStackInterface;
import model.ADTs.MyToySemaphoreInterface;
import model.ProgramState;
import model.Triplet;
import model.exceptions.InterpreterException;
import model.exceptions.StatementException;
import model.type.IntType;
import model.type.Type;
import model.value.IntValue;
import model.value.Value;

public class AcquireStatement implements Statement{
    private final String var;


    public AcquireStatement(String var) {
        this.var = var;
    }

    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        ADTDictionaryInterface<String, Value> symbolTable = state.getSymbolTable();
        MyToySemaphoreInterface<Triplet> semTable = state.getToySemaphoreTable();
        ADTStackInterface<Statement> stack = state.getExeStack();

        if(!symbolTable.isDefined(this.var))
            throw new StatementException("Variable is not in symbol table");
        Value varVal = symbolTable.lookup(this.var);
        if(!varVal.getType().equals(new IntType()))
            throw new StatementException("Variable's value is not of type int");

        int foundIndex = ((IntValue) varVal).getValue();

        if(!semTable.exists(foundIndex))
            throw new StatementException("Index does not exist");

        Triplet triplet = semTable.get(foundIndex);
        if(triplet.first - triplet.third > triplet.second.size()){
            if(!triplet.second.contains(state.getId_thread()))
                triplet.second.add(state.getId_thread());
        } else
            stack.push(this);

        state.setExeStack(stack);
        state.setToySemaphoreTable(semTable);
        return null;
    }

    @Override
    public Statement deepCopy() {
        return new AcquireStatement(this.var);
    }

    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        return table;
    }

    @Override
    public String toString() {
        return "ToyAcquire(" + this.var + ")";
    }
}
