package model.statement;

import model.exceptions.AdtException;
import model.exceptions.InterpreterException;
import model.ADTs.ADTDictionary;
import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTStack;
import model.ADTs.ADTStackInterface;
import model.ProgramState;
import model.type.Type;
import model.value.StringValue;
import model.value.Value;

import java.io.BufferedReader;
import java.util.Map;
import java.util.stream.Collectors;

public class ForkStatement implements Statement{
    private final Statement forkStatement;

    public ForkStatement(Statement forkStatement){
        this.forkStatement = forkStatement;
    }

    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        ADTStackInterface<Statement> newExeStack = new ADTStack<>();
        newExeStack.push(forkStatement);
        ADTDictionaryInterface<String, Value> newSymTable;
        newSymTable = this.deepCopySymbolTabel(state.getSymbolTable());

        ProgramState newProgramState = new ProgramState(newExeStack, newSymTable, state.getOut(), state.getFileTable(), state.getHeap(), state.getToySemaphoreTable());
        newProgramState.setId();
        return newProgramState;
    }

    @Override
    public Statement deepCopy() {
        return new ForkStatement(this.forkStatement);
    }

    private ADTDictionaryInterface<String, Value> deepCopySymbolTabel(ADTDictionaryInterface<String, Value> oldSymbolTable) throws AdtException {
        ADTDictionaryInterface<String, Value> newSymTable = new ADTDictionary<>();

        for(Map.Entry<String, Value> element: oldSymbolTable.getContent().entrySet()){
            String newKey = element.getKey();
            Value newValue = element.getValue().deepCopy();
            newSymTable.add(newKey, newValue);
        }
        return newSymTable;
    }

    @Override
    public String toString() {
        return "fork(" + this.forkStatement.toString() + ")";
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        forkStatement.typecheck(table.deepCopy());
        return table;
    }

}
