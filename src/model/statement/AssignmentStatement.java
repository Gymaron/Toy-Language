package model.statement;

import model.ADTs.ADTDictionary;
import model.ADTs.ADTDictionaryInterface;
import model.exceptions.InterpreterException;
import model.exceptions.StatementException;
import model.exceptions.TypeException;
import model.expression.Expression;
import model.ProgramState;
import model.type.Type;
import model.value.Value;

public class AssignmentStatement implements Statement {
    private String id;
    private Expression expression;
    public AssignmentStatement(String variableName, Expression expression) {
        this.id = variableName;
        this.expression = expression;
    }
    @Override
    public ProgramState execute(ProgramState state) throws InterpreterException {
        ADTDictionaryInterface<String, Value> symbolTable = state.getSymbolTable();
        if(state.getSymbolTable().isDefined(id)) {
            var value = expression.evaluate(symbolTable,state.getHeap());
            var expressionType = value.getType();
            var variableType = (symbolTable.lookup(id).getType());
            if (!(expressionType.equals(variableType))) {
                throw new StatementException("variable model.type mismatch");
            }
            state.getSymbolTable().update(id,value);
        }
        else throw new StatementException("the used variable is not defined");
        state.setSymbolTable(symbolTable);
        return state;
    }
    @Override
    public String toString(){
        return id + "=" + expression.toString();
    }
    @Override
    public Statement deepCopy() {
        return new AssignmentStatement(id, expression.deepCopy());
    }
    @Override
    public ADTDictionaryInterface<String, Type> typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        Type variableType = table.lookup(id);
        Type expressionType = expression.typecheck(table);
        if (variableType.equals(expressionType)) {
            return table;
        } else {
            throw new TypeException("Not the same type on assignment");
        }
    }
}
