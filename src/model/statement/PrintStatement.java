package model.statement;

import model.ADTs.ADTDictionaryInterface;
import model.exceptions.InterpreterException;
import model.expression.Expression;
import model.ProgramState;
import model.type.Type;

public class PrintStatement implements Statement {
    private final Expression expression;
    public PrintStatement(Expression expression) {
        this.expression = expression;
    }
    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        var out1 = state.getOut();
        out1.add(expression.evaluate(state.getSymbolTable(),state.getHeap()));
        state.setOut(out1);
        return state;
    }
    @Override
    public String toString(){
        return "print(" + this.expression.toString() + ")";
    }
    @Override
    public Statement deepCopy() {
        return new PrintStatement(expression.deepCopy());
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        expression.typecheck(table);
        return table;
    }
}
