package model.statement;

import com.sun.jdi.IntegerValue;
import model.exceptions.FileException;
import model.exceptions.InterpreterException;
import model.exceptions.StatementException;
import model.ADTs.ADTDictionaryInterface;
import model.exceptions.TypeException;
import model.expression.Expression;
import model.ProgramState;
import model.type.IntType;
import model.type.StringType;
import model.type.Type;
import model.value.IntValue;
import model.value.StringValue;
import model.value.Value;

import java.io.BufferedReader;
import java.io.IOException;

public class ReadFileStatement implements Statement{
    private final Expression expression;
    private final String varName;

    public ReadFileStatement(Expression expression, String varName) {
        this.expression = expression;
        this.varName = varName;
    }

    @Override
    public String toString(){
        return "readFile(" + this.expression.toString() + ", " + this.varName + ")";
    }

    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        ADTDictionaryInterface<String, Value> symbolTable = state.getSymbolTable();
        ADTDictionaryInterface<StringValue, BufferedReader> fileTable = state.getFileTable();

        if(!symbolTable.isDefined(this.varName))
            throw new FileException("varName " + this.varName + " is not defined in symbol table");
        Value val = symbolTable.lookup(this.varName);
        if (!val.getType().equals(new IntType()))
            throw new StatementException("ReadFile value is not an integer");

        Value valExpr = expression.evaluate(symbolTable,state.getHeap());
        if (!valExpr.getType().equals(new StringType()))
            throw new StatementException("ReadFile expression's value type is not a string");

        StringValue valString = (StringValue) valExpr;
        if (fileTable.isDefined(valString)) {
            try {
                BufferedReader reader = fileTable.lookup(valString);
                String line = reader.readLine();
                IntValue intVal;
                if (line == null)
                    intVal = new IntValue(0);
                else
                    intVal = new IntValue(Integer.parseInt(line));
                symbolTable.update(this.varName, intVal);
                state.setSymbolTable(symbolTable);
            } catch (IOException exception) {
                throw new FileException("Cannot read from file");
            }
        } else{
            throw new StatementException("ReadFile expression's string value is defined in file table");
        }

        return state;
    }
    @Override
    public Statement deepCopy() {
        return new ReadFileStatement(expression.deepCopy(), varName);
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        Type expressionType = expression.typecheck(table);
        Type variableType = table.lookup(varName);
        if (expressionType.equals(new StringType())) {
            if (variableType.equals(new IntType())) {
                return table;
            } else {
                throw new TypeException("Variable not of type int");
            }
        } else {
            throw new TypeException("Expression not of type string");
        }
    }
}
