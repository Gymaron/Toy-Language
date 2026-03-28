package model.statement;

import model.exceptions.FileException;
import model.exceptions.InterpreterException;
import model.exceptions.StatementException;
import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTListInterface;
import model.ADTs.ADTStackInterface;
import model.exceptions.TypeException;
import model.expression.Expression;
import model.ProgramState;
import model.type.StringType;
import model.type.Type;
import model.value.BoolValue;
import model.value.StringValue;
import model.value.Value;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class OpenReadFileStatement implements Statement{
    private final Expression expression;

    public OpenReadFileStatement(Expression expression) {
        this.expression = expression;
    }

    @Override
    public String toString(){
        return "open(" + this.expression.toString() + ")";
    }

    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        ADTDictionaryInterface<String, Value> symbolTable = state.getSymbolTable();
        ADTDictionaryInterface<StringValue, BufferedReader> fileTable = state.getFileTable();
        Value val = expression.evaluate(symbolTable,state.getHeap());
        if (val.getType().equals(new StringType())){
            StringValue stringVal = (StringValue) val; // down casting
            if(fileTable.isDefined(stringVal))
                throw new StatementException("File is already opened");
            else {
                try {
                    BufferedReader reader = new BufferedReader(new FileReader(stringVal.getValue()));
                    fileTable.add(stringVal, reader);
                } catch (IOException exception) {
                    throw new FileException("File cannot be opened " + exception.getMessage());
                }
            }
        } else
            throw new StatementException("OpenReadFile expression is not a string");

        state.setFileTable(fileTable);
        return state;
    }
    @Override
    public Statement deepCopy() {
        return new OpenReadFileStatement(expression.deepCopy());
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
