package model.expression;

import model.ADTs.ADTHeapInterface;
import model.exceptions.ExpressionException;
import model.exceptions.InterpreterException;
import model.ADTs.ADTDictionaryInterface;
import model.exceptions.TypeException;
import model.type.BoolType;
import model.type.IntType;
import model.type.Type;
import model.value.BoolValue;
import model.value.IntValue;
import model.value.Value;

public class RelationalExpression implements Expression{
    private final Expression expression1;
    private final Expression expression2;
    private final String op;

    public RelationalExpression( String op, Expression expression1, Expression expression2) {
        this.expression1 = expression1;
        this.expression2 = expression2;
        this.op = op;
    }

    @Override
    public String toString() {
        return expression1.toString() + " " + this.op + " " + this.expression2;
    }

    @Override
    public Value evaluate(ADTDictionaryInterface<String, Value> SymbolTable, ADTHeapInterface<Value> Heap) throws InterpreterException {
        Value v1, v2;
        v1 = expression1.evaluate(SymbolTable,Heap);

        if (v1.getType().equals(new IntType())) {
            v2 = expression2.evaluate(SymbolTable,Heap);
            if (v2.getType().equals(new IntType())) {
                IntValue integerValue1 = (IntValue) v1;
                IntValue integerValue2 = (IntValue) v2;
                int n1, n2;
                n1 = integerValue1.getValue();
                n2 = integerValue2.getValue();

                switch (op) {
                    case "<" -> {return new BoolValue(n1 < n2);}
                    case "<=" -> {return new BoolValue(n1 <= n2);}
                    case "==" -> {return new BoolValue(n1 == n2);}
                    case "!=" -> {return new BoolValue(n1 != n2);}
                    case ">" -> {return new BoolValue(n1 > n2);}
                    case ">=" -> {return new BoolValue(n1 >= n2);}
                    default -> throw new ExpressionException("Operation invalid!");
                }
            } else
                throw new ExpressionException("The second operand is not an integer");
        } else
            throw new ExpressionException("The first operand is not an integer");

    }
    @Override
    public Expression deepCopy() {
        return new RelationalExpression(op, expression1.deepCopy(), expression2.deepCopy());
    }
    @Override
    public Type typecheck(ADTDictionaryInterface<String, Type> table) throws InterpreterException {
        Type type1, type2;
        type1 = expression1.typecheck(table);
        type2 = expression2.typecheck(table);
        if (type1.equals(new IntType())) {
            if (type2.equals(new IntType())) {
                return new BoolType();
            } else {
                throw new TypeException("Second operand is not an integer");
            }
        } else {
            throw new TypeException("First operand is not an integer");
        }
    }
}
