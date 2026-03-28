package model.expression;

import model.ADTs.ADTDictionary;
import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTHeapInterface;
import model.exceptions.ExpressionException;
import model.exceptions.InterpreterException;
import model.exceptions.TypeException;
import model.type.BoolType;
import model.type.Type;
import model.value.BoolValue;
import model.value.Value;

public class LogicExpression implements Expression{
    Expression first;
    Expression second;
    String operator;
    public LogicExpression(Expression first, Expression second,String operator) {
        this.first = first;
        this.second = second;
        this.operator = operator;
    }
    @Override
    public Value evaluate(ADTDictionaryInterface<String,Value> symbolTable, ADTHeapInterface<Value> Heap) throws InterpreterException {
        Value left_value = first.evaluate(symbolTable,Heap);
        Value right_value = second.evaluate(symbolTable,Heap);
        if(!(left_value instanceof BoolValue leftBoolValue))
        {
            throw new ExpressionException("Left model.value is not an boolean");
        }
        if(!(right_value instanceof BoolValue rightBoolValue))
        {
            throw new ExpressionException("Right model.value is not an boolean");
        }
        return switch(operator){
            case "&&" -> new BoolValue(leftBoolValue.getValue() && rightBoolValue.getValue());
            case "||" -> new BoolValue(leftBoolValue.getValue() || rightBoolValue.getValue());
            default -> throw new ExpressionException("Unknown operator");
        };
    }
    @Override
    public String toString() {
        return switch (operator) {
            case "&&" -> first.toString() + "&" + second.toString();
            case "||" -> first.toString() + "|" + second.toString();
            default -> "";
        };
    }
    @Override
    public Expression deepCopy() {
        return new LogicExpression(first.deepCopy(), second.deepCopy(), operator);
    }
    @Override
    public Type typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        Type type1, type2;
        type1 = first.typecheck(table);
        type2 = second.typecheck(table);
        if (type1.equals(new BoolType())) {
            if (type2.equals(new BoolType())) {
                return new BoolType();
            } else {
                throw new TypeException("Second operand is not an integer");
            }
        } else {
            throw new TypeException("First operand is not an integer");
        }
    }
}
