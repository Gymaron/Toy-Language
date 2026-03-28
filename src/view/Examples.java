package view;

import model.expression.*;
import model.statement.*;
import model.type.BoolType;
import model.type.IntType;
import model.type.RefType;
import model.type.StringType;
import model.value.BoolValue;
import model.value.IntValue;
import model.value.StringValue;

public class Examples {

    Statement example1 = new CompoundStatement(
            new VariableDeclarationStatement("v", new IntType()),
            new CompoundStatement(
                    new AssignmentStatement("v", new ValueExpression(new IntValue(2))),
                    new PrintStatement(new VariableExpression("v"))
            )
    );
    Statement example2 = new CompoundStatement(
            new VariableDeclarationStatement("a", new IntType()),
            new CompoundStatement(
                    new VariableDeclarationStatement("b", new IntType()),
                    new CompoundStatement(
                            new AssignmentStatement(
                                    "a",
                                    new ArithmeticExpression(
                                            new ValueExpression(new IntValue(2)),
                                            new ArithmeticExpression(new ValueExpression(new IntValue(3)),
                                                                    new ValueExpression(new IntValue(5)),
                                                            '*'
                                            ),
                                            '+'

                                    )
                            ),
                            new CompoundStatement(
                                    new AssignmentStatement(
                                            "b",
                                            new ArithmeticExpression(new VariableExpression("a"),
                                                    new ValueExpression(new IntValue(1)),
                                                    '+'
                                            )
                                    ),
                                    new PrintStatement(new VariableExpression("b"))
                            )
                    )
            )
    );
    Statement example3 = new CompoundStatement(
            new VariableDeclarationStatement("a", new BoolType()),
            new CompoundStatement(
                    new VariableDeclarationStatement("v", new IntType()),
                    new CompoundStatement(
                            new AssignmentStatement("a", new ValueExpression(new BoolValue(true))),
                            new CompoundStatement(
                                    new IfStatement(
                                            new VariableExpression("a"),
                                            new AssignmentStatement("v", new ValueExpression(new IntValue(2))),
                                            new AssignmentStatement("v", new ValueExpression(new IntValue(3)))
                                    ),
                                    new PrintStatement(new VariableExpression("v"))
                            )
                    )
            )
    );
    Statement example4 = new CompoundStatement(
            new VariableDeclarationStatement("varf", new StringType()),
            new CompoundStatement(
                    new AssignmentStatement("varf", new ValueExpression(new StringValue("test.in"))),
                    new CompoundStatement(
                            new OpenReadFileStatement(new VariableExpression("varf")),
                            new CompoundStatement(
                                    new VariableDeclarationStatement("varc", new IntType()),
                                    new CompoundStatement(
                                            new ReadFileStatement(new VariableExpression("varf"), "varc"),
                                            new CompoundStatement(
                                                    new PrintStatement(new VariableExpression("varc")),
                                                    new CompoundStatement(
                                                            new ReadFileStatement(new VariableExpression("varf"), "varc"),
                                                            new CompoundStatement(
                                                                    new PrintStatement(new VariableExpression("varc")),
                                                                    new CloseReadFileStatement(new VariableExpression("varf"))
                                                            )
                                                    )
                                            )
                                    )
                            )
                    )
            )
    );
    Statement example5 = new CompoundStatement(
            new VariableDeclarationStatement("v", new RefType(new IntType())),
            new CompoundStatement(
                    new HeapAllocationStatement("v", new ValueExpression(new IntValue(20))),
                    new CompoundStatement(
                            new VariableDeclarationStatement("a", new RefType(new RefType(new IntType()))),
                            new CompoundStatement(
                                    new HeapAllocationStatement("a",new VariableExpression("v")),
                                    new CompoundStatement(
                                            new PrintStatement(new VariableExpression("v")),
                                            new PrintStatement(new VariableExpression("a"))
                                    )
                            )
                    )
            )
    );

    Statement example6 = new CompoundStatement(
            new VariableDeclarationStatement("v", new RefType(new IntType())),
            new CompoundStatement(
                    new HeapAllocationStatement("v", new ValueExpression(new IntValue(20))),
                    new CompoundStatement(
                            new VariableDeclarationStatement("a", new RefType(new RefType(new IntType()))),
                            new CompoundStatement(
                                    new HeapAllocationStatement("a",new VariableExpression("v")),
                                    new CompoundStatement(
                                            new PrintStatement(new ReadHeapExpression(new VariableExpression("v"))),
                                            new PrintStatement(
                                                    new ArithmeticExpression(
                                                            new ReadHeapExpression(new ReadHeapExpression(new VariableExpression("a"))),
                                                            new ValueExpression(new IntValue(5)),
                                                            '+'
                                                    )
                                            )
                                    )
                            )
                    )
            )
    );

    Statement example7 = new CompoundStatement(
            new VariableDeclarationStatement("v", new RefType(new IntType())),
            new CompoundStatement(
                    new HeapAllocationStatement("v", new ValueExpression(new IntValue(20))),
                    new CompoundStatement(
                            new PrintStatement(new ReadHeapExpression(new VariableExpression("v"))),
                            new CompoundStatement(
                                    new HeapWritingStatement("v", new ValueExpression(new IntValue(30))),
                                    new PrintStatement(new ArithmeticExpression(
                                            new ReadHeapExpression(new VariableExpression("v")),
                                            new ValueExpression(new IntValue(5)),
                                            '+'
                                    ))
                            )
                    )
            )
    );

    Statement example8 = new CompoundStatement(
            new VariableDeclarationStatement("v", new RefType(new IntType())),
            new CompoundStatement(
                    new HeapAllocationStatement("v", new ValueExpression(new IntValue(20))),
                    new CompoundStatement(
                            new VariableDeclarationStatement("a", new RefType(new RefType(new IntType()))),
                            new CompoundStatement(
                                    new HeapAllocationStatement("a",new VariableExpression("v")),
                                    new CompoundStatement(
                                            new HeapAllocationStatement("v", new ValueExpression(new IntValue(30))),
                                            new PrintStatement(
                                                    new ReadHeapExpression(new ReadHeapExpression(new VariableExpression("a")))
                                            )
                                    )
                            )
                    )
            )
    );

    Statement example9 = new CompoundStatement(
            new VariableDeclarationStatement("v", new IntType()),
            new CompoundStatement(
                    new AssignmentStatement("v", new ValueExpression(new IntValue(4))),
                    new CompoundStatement(
                            new WhileStatement(
                                    new RelationalExpression(
                                            ">",
                                            new VariableExpression("v"),
                                            new ValueExpression(new IntValue(0))),
                                    new CompoundStatement(
                                            new PrintStatement(new VariableExpression("v")),
                                            new AssignmentStatement(
                                                    "v",
                                                    new ArithmeticExpression(
                                                            new VariableExpression("v"),
                                                            new ValueExpression(new IntValue(1)),
                                                            '-')
                                            )
                                    )
                            ),
                            new PrintStatement(new VariableExpression("v"))
                    )
            )
    );
    Statement example10 = new CompoundStatement(
            new VariableDeclarationStatement("v", new IntType()),
            new CompoundStatement(
                    new VariableDeclarationStatement("a", new RefType(new IntType())),
                    new CompoundStatement(
                            new AssignmentStatement("v", new ValueExpression(new IntValue(10))),
                            new CompoundStatement(
                                    new HeapAllocationStatement("a", new ValueExpression(new IntValue(22))),
                                    new CompoundStatement(
                                            new ForkStatement(
                                                    new CompoundStatement(
                                                            new HeapWritingStatement("a", new ValueExpression(new IntValue(30))),
                                                            new CompoundStatement(
                                                                    new AssignmentStatement("v", new ValueExpression(new IntValue(32))),
                                                                    new CompoundStatement(
                                                                            new PrintStatement(new VariableExpression("v")),
                                                                            new PrintStatement(new ReadHeapExpression(new VariableExpression("a")))
                                                                    )
                                                            )
                                                    )
                                            ),
                                            new CompoundStatement(
                                                    new PrintStatement(new VariableExpression("v")),
                                                    new PrintStatement(new ReadHeapExpression(new VariableExpression("a")))
                                            )
                                    )
                            )
                    )
            )
    );
    Statement example11 = new CompoundStatement(
            new VariableDeclarationStatement("v1", new RefType(new IntType())),
            new CompoundStatement(
                    new VariableDeclarationStatement("cnt", new IntType()),
                    new CompoundStatement(
                            new HeapAllocationStatement("v1", new ValueExpression(new IntValue(2))),
                            new CompoundStatement(
                                    new NewSemaphoreStatement("cnt", new ReadHeapExpression(new VariableExpression("v1")), new ValueExpression(new IntValue(1))),
                                    new CompoundStatement(
                                            new ForkStatement(
                                                    new CompoundStatement(
                                                            new AcquireStatement("cnt"),
                                                            new CompoundStatement(
                                                                    new HeapWritingStatement(
                                                                            "v1",
                                                                            new ArithmeticExpression(new ReadHeapExpression(new VariableExpression("v1")), new ValueExpression(new IntValue(10)),'*'
                                                                            )
                                                                    ),
                                                                    new CompoundStatement(
                                                                            new PrintStatement(new ReadHeapExpression(new VariableExpression("v1"))),
                                                                            new ReleaseStatement("cnt")
                                                                    )
                                                            )
                                                    )
                                            ),
                                            new CompoundStatement(
                                                    new ForkStatement(
                                                            new CompoundStatement(
                                                                    new AcquireStatement("cnt"),
                                                                    new CompoundStatement(
                                                                            new HeapWritingStatement(
                                                                                    "v1",
                                                                                    new ArithmeticExpression(new ReadHeapExpression(new VariableExpression("v1")), new ValueExpression(new IntValue(10)),'*'
                                                                                    )
                                                                            ),
                                                                            new CompoundStatement(
                                                                                    new CompoundStatement(
                                                                                            new HeapWritingStatement(
                                                                                                    "v1",
                                                                                                    new ArithmeticExpression(new ReadHeapExpression(new VariableExpression("v1")), new ValueExpression(new IntValue(2)),'*'
                                                                                                    )
                                                                                            ),
                                                                                            new PrintStatement(new ReadHeapExpression(new VariableExpression("v1")))
                                                                                    ),
                                                                                    new ReleaseStatement("cnt")
                                                                            )
                                                                    )
                                                            )
                                                    ),
                                                    new CompoundStatement(
                                                            new AcquireStatement("cnt"),
                                                            new CompoundStatement(
                                                                    new PrintStatement(new ArithmeticExpression(new ReadHeapExpression(new VariableExpression("v1")), new ValueExpression(new IntValue(1)),'-')),
                                                                    new ReleaseStatement("cnt")
                                                            )
                                                    )
                                            )
                                    )
                            )
                    )
            )
    );
    Statement example12 = new CompoundStatement(
            new VariableDeclarationStatement("b",new BoolType()),
            new CompoundStatement(
                    new VariableDeclarationStatement("c",new IntType()),
                    new CompoundStatement(
                            new AssignmentStatement("b",new ValueExpression(new BoolValue(true))),
                            new CompoundStatement(
                                    new ConditionalAssignmentStatement("c",new VariableExpression("b"),new ValueExpression(new IntValue(100)),new ValueExpression(new IntValue(200))),
                                    new CompoundStatement(
                                            new PrintStatement(new VariableExpression("c")),
                                            new CompoundStatement(
                                                    new ConditionalAssignmentStatement("c", new ValueExpression(new BoolValue(false)),new ValueExpression(new IntValue(100)),new ValueExpression(new IntValue(200))),
                                                    new PrintStatement(new VariableExpression("c"))
                                            )
                                    )
                            )
                    )
            )
    );
    public Statement[] exampleList(){
        return new Statement[]{example1, example2, example3, example4, example5, example6, example7, example8,
                example9,example10,example11,example12};
    }
}