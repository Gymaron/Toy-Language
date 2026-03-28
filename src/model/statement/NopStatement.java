package model.statement;

import model.ADTs.ADTDictionaryInterface;
import model.exceptions.InterpreterException;
import model.ProgramState;
import model.type.Type;

public class NopStatement implements Statement {
    public NopStatement() {}
    @Override
    public ProgramState execute(ProgramState programState) throws InterpreterException {
        return programState;
    }
    @Override
    public String toString() {
        return "\n";
    }
    @Override
    public Statement deepCopy() {
        return new NopStatement();
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        return table;
    }
}
