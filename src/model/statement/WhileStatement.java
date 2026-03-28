package model.statement;

import model.ADTs.ADTDictionaryInterface;
import model.exceptions.InterpreterException;
import model.exceptions.StatementException;
import model.ADTs.ADTStackInterface;
import model.exceptions.TypeException;
import model.expression.Expression;
import model.ProgramState;
import model.type.BoolType;
import model.type.Type;
import model.value.BoolValue;
import model.value.Value;

public class WhileStatement implements Statement{
    private final Expression expression;
    private final Statement statement;

    public WhileStatement(Expression expression, Statement statement) {
        this.expression = expression;
        this.statement = statement;
    }

    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        ADTStackInterface<Statement> stack = state.getExeStack();

        Value valExpr = this.expression.evaluate(state.getSymbolTable(), state.getHeap());
        if (!valExpr.getType().equals(new BoolType()))
            throw new StatementException("Expression not of type bool");

        if (valExpr.equals(new BoolValue(true))) {
            stack.push(new WhileStatement(this.expression, this.statement));
            stack.push(this.statement);
        }

        state.setExeStack(stack);
        return state;
    }

    @Override
    public String toString() {
        return "while(" + this.expression.toString() + ") { " + this.statement.toString() + " }";
    }

    @Override
    public Statement deepCopy() {
        return new WhileStatement(this.expression, this.statement);
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        Type expressionType = expression.typecheck(table);
        if (expressionType.equals(new BoolType())) {
            statement.typecheck(table.deepCopy());
            return table;
        } else {
            throw new TypeException("Condition not of type bool");
        }
    }
}
