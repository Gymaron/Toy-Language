package model.expression;

import model.ADTs.ADTDictionary;
import model.ADTs.ADTDictionaryInterface;
import model.ADTs.ADTHeapInterface;
import model.exceptions.ExpressionException;
import model.exceptions.InterpreterException;
import model.exceptions.TypeException;
import model.type.IntType;
import model.type.Type;
import model.value.IntValue;
import model.value.Value;

public class ArithmeticExpression  implements Expression{
    private final Expression left_expression;
    private final Expression right_expression;
    private final char operator;
    public ArithmeticExpression(Expression left_expression, Expression right_expression, char operator) {
        this.left_expression = left_expression;
        this.right_expression = right_expression;
        this.operator = operator;
    }
    @Override
    public Value evaluate(ADTDictionaryInterface<String,Value> symbolTable, ADTHeapInterface<Value> Heap) throws InterpreterException {
        Value left_value = left_expression.evaluate(symbolTable,Heap);
        Value right_value = right_expression.evaluate(symbolTable,Heap);
        if(!(left_value instanceof IntValue leftIntValue))
        {
            throw new ExpressionException("Left model.value is not an integer");
        }
        if(!(right_value instanceof IntValue rightIntValue))
        {
            throw new ExpressionException("Right model.value is not an integer");
        }
        if(rightIntValue.getValue() == 0 && operator == '/'){
            throw new ExpressionException("Cannot divide by zero");}
        return switch(operator){
            case '+' -> new IntValue(leftIntValue.getValue() + rightIntValue.getValue());
            case '-' -> new IntValue(leftIntValue.getValue() - rightIntValue.getValue());
            case '*' -> new IntValue(leftIntValue.getValue() * rightIntValue.getValue());
            case '/' -> new IntValue(leftIntValue.getValue() / rightIntValue.getValue());
            default -> throw new ExpressionException("Unknown operator");
        };
    }
    @Override
    public String toString() {
        return switch (operator) {
            case '+' -> left_expression.toString() + "+" + right_expression.toString();
            case '-' -> left_expression.toString() + "-" + right_expression.toString();
            case '*' -> left_expression.toString() + "*" + right_expression.toString();
            case '/' -> left_expression.toString() + '/' + right_expression.toString();
            default -> "";
        };
    }
    @Override
    public Expression deepCopy() {
        return new ArithmeticExpression(left_expression.deepCopy(), right_expression.deepCopy(), operator);
    }
    @Override
    public Type typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        Type type1, type2;
        type1 = left_expression.typecheck(table);
        type2 = right_expression.typecheck(table);
        if (type1.equals(new IntType())) {
            if (type2.equals(new IntType())) {
                return new IntType();
            } else {
                throw new TypeException("Second operand is not an integer");
            }
        } else {
            throw new TypeException("First operand is not an integer");
        }
    }
}
