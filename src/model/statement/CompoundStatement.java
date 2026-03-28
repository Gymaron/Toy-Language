package model.statement;

import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTStackInterface;
import model.exceptions.InterpreterException;
import model.ProgramState;
import model.type.Type;

public class CompoundStatement implements Statement{
    private final Statement first;
    private final Statement second;
    public CompoundStatement(Statement first, Statement second){
        this.first = first;
        this.second = second;
    }
    @Override
    public String toString(){
        return "(" + this.first.toString() + ";" + this.second.toString() + ")";
    }
    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        ADTStackInterface<Statement> executionStack=state.getExeStack();
        executionStack.push(this.second);
        executionStack.push(this.first);
        state.setExeStack(executionStack);
        return state;
    }
    @Override
    public Statement deepCopy() {
        return new CompoundStatement(first.deepCopy(), second.deepCopy());
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        return second.typecheck(first.typecheck(table));
    }

}
