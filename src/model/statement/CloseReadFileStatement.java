package model.statement;

import model.exceptions.FileException;
import model.exceptions.InterpreterException;
import model.exceptions.StatementException;
import model.ADTs.ADTDictionaryInterface;
import model.exceptions.TypeException;
import model.expression.Expression;
import model.ProgramState;
import model.type.StringType;
import model.type.Type;
import model.value.StringValue;
import model.value.Value;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CloseReadFileStatement implements Statement{
    private final Expression expression;

    public CloseReadFileStatement(Expression expression) {
        this.expression = expression;
    }

    @Override
    public String toString(){
        return "closeReadFile(" + this.expression.toString() + ")";
    }

    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        ADTDictionaryInterface<String, Value> symbolTable = state.getSymbolTable();
        ADTDictionaryInterface<StringValue, BufferedReader> fileTable = state.getFileTable();
        Value val = expression.evaluate(symbolTable,state.getHeap());
        if (val.getType().equals(new StringType())){
            StringValue stringVal = (StringValue) val; // down casting
            if(!fileTable.isDefined(stringVal))
                throw new StatementException("File does not exist");
            else {
                try {
                    BufferedReader reader = fileTable.lookup(stringVal);
                    reader.close();
                    fileTable.remove(stringVal);
                } catch (IOException exception) {
                    throw new FileException("File cannot be close " + exception.getMessage());
                }
            }
        } else
            throw new StatementException("CloseReadFile expression is not a string");

        state.setFileTable(fileTable);
        return state;
    }
    @Override
    public Statement deepCopy() {
        return new CloseReadFileStatement(expression.deepCopy());
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        Type type = expression.typecheck(table);
        if (type.equals(new StringType())) {
            return table;
        } else {
            throw new TypeException("Expression not of type string");
        }
    }
}
