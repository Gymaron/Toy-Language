package model.statement;

import model.ADTs.ADTDictionaryInterface;
import model.exceptions.InterpreterException;
import model.exceptions.StatementException;
import model.ProgramState;
import model.type.Type;

public class VariableDeclarationStatement implements Statement{
    private final Type type;
    private final String variableName;
    public  VariableDeclarationStatement(String variableName,Type type) {
        this.type = type;
        this.variableName = variableName;
    }
    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        var symbolTable=state.getSymbolTable();
        if(symbolTable.isDefined(variableName)){
            throw new StatementException("Variable "+variableName+" is already defined");
        }
        symbolTable.add(variableName,type.getDefault());
        state.setSymbolTable(symbolTable);
        return state;
    }
    @Override
    public String toString() {
        return type.toString() + " " + variableName;
    }
    @Override
    public Statement deepCopy() {
        return new VariableDeclarationStatement(variableName, type);
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        table.add(variableName, type);
        return table;
    }
}
