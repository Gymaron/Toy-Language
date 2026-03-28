package model.statement;

import model.ADTs.ADTDictionaryInterface;
import model.exceptions.InterpreterException;
import model.exceptions.StatementException;
import model.exceptions.TypeException;
import model.expression.Expression;
import model.ProgramState;
import model.type.BoolType;
import model.type.Type;
import model.value.BoolValue;
import model.value.Value;

public class IfStatement implements Statement {
    private final Expression expression;
    private final Statement thenStatement;
    private final Statement elseStatement;
    public IfStatement(Expression expression, Statement thenStatement, Statement elseStatement) {
        this.expression = expression;
        this.thenStatement = thenStatement;
        this.elseStatement = elseStatement;
    }
    @Override
    public ProgramState execute(ProgramState programState) throws InterpreterException {
        var symbolTable = programState.getSymbolTable();
        var exestack=programState.getExeStack();
        Value condition=expression.evaluate(symbolTable, programState.getHeap());
        if(!condition.getType().equals(new BoolType())) {
            throw new StatementException("Expression is not a boolean");
        }
        else{
            if (condition.equals(new BoolValue(true))) {
                exestack.push(thenStatement);
            }
            else{
                exestack.push(elseStatement);
            }
        }
        programState.setExeStack(exestack);
       return programState;
    }
    @Override
    public String toString(){
        return "(IF(" + expression.toString() + ") THEN(" + thenStatement.toString() + ")ELSE(" + elseStatement.toString() + "))";
    }
    @Override
    public Statement deepCopy() {
        return new IfStatement(
                expression.deepCopy(),
                thenStatement.deepCopy(),
                elseStatement.deepCopy()
        );
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        Type expressionType = expression.typecheck(table);
        if (expressionType.equals(new BoolType())) {
            thenStatement.typecheck(table.deepCopy());
            elseStatement.typecheck(table.deepCopy());
            return table;
        } else {
            throw new TypeException("Condition not of type bool");
        }
    }
}
