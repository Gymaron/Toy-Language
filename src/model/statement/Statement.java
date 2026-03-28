package model.statement;

import model.ADTs.ADTDictionaryInterface;
import model.exceptions.InterpreterException;
import model.ProgramState;
import model.type.Type;

public interface Statement {
    ProgramState execute(ProgramState state) throws InterpreterException;
    public Statement deepCopy();
    ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException;
}
