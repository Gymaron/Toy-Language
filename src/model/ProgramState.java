package model;

import model.ADTs.*;
import model.statement.Statement;
import model.value.StringValue;
import model.value.Value;
import model.exceptions.InterpreterException;

import java.io.BufferedReader;

public class ProgramState {
    private ADTStackInterface<Statement> exeStack;
    private ADTDictionaryInterface<String, Value> symbolTable;
    private ADTListInterface<Value> out;
    private ADTDictionaryInterface<StringValue, BufferedReader> fileTable;
    private MyToySemaphoreInterface<Triplet> toySemaphoreTable;
    private ADTHeapInterface<Value> heap;
    Statement originalProgram;
    private static int currentID = 1;
    private int id;

    public synchronized void setId() {
        currentID++;
        this.id = currentID;
    }


    public ProgramState(ADTStackInterface<Statement> exeStack, ADTDictionaryInterface<String, Value> symbolTable,
                        ADTListInterface<Value> out) {
        this.exeStack = exeStack;
        this.symbolTable = symbolTable;
        this.out = out;
    }

    public ProgramState(ADTStackInterface<Statement> exeStack, ADTDictionaryInterface<String, Value> symbolTable,
                        ADTListInterface<Value> out, ADTDictionaryInterface<StringValue, BufferedReader> fileTable,
                        ADTHeapInterface<Value> heap,MyToySemaphoreInterface<Triplet> toySemaphoreTable,Statement originalProgram) {
        this.exeStack = exeStack;
        this.symbolTable = symbolTable;
        this.out = out;
        this.originalProgram = originalProgram;
        this.fileTable = fileTable;
        this.heap = heap;
        this.id = 1;
        this.toySemaphoreTable = toySemaphoreTable;

        if(this.originalProgram != null) {
            exeStack.push(this.originalProgram);
        }
    }

    public ProgramState(ADTStackInterface<Statement> exeStack, ADTDictionaryInterface<String, Value> symbolTable,
                        ADTListInterface<Value> out, ADTDictionaryInterface<StringValue, BufferedReader> fileTable,
                        ADTHeapInterface<Value> heap,MyToySemaphoreInterface<Triplet> toySemaphoreTable) {
        this.exeStack = exeStack;
        this.symbolTable = symbolTable;
        this.out = out;
        this.fileTable = fileTable;
        this.heap = heap;
        this.toySemaphoreTable = toySemaphoreTable;
    }

    public ADTStackInterface<Statement> getExeStack() {
        return exeStack;
    }

    public void setExeStack(ADTStackInterface<Statement> exeStack) {
        this.exeStack = exeStack;
    }

    public ADTDictionaryInterface<String, Value> getSymbolTable() {
        return symbolTable;
    }

    public void setSymbolTable(ADTDictionaryInterface<String, Value> symbolTable) {
        this.symbolTable = symbolTable;
    }

    public ADTListInterface<Value> getOut() {
        return out;
    }

    public void setOut(ADTListInterface<Value> out) {
        this.out = out;
    }

    public Statement getOriginalProgram() {
        return originalProgram;
    }

    public void setOriginalProgram(Statement originalProgram) {
        this.originalProgram = originalProgram;
    }

    public ADTDictionaryInterface<StringValue, BufferedReader> getFileTable() {
        return fileTable;
    }

    public void setFileTable(ADTDictionaryInterface<StringValue, BufferedReader> fileTable) {
        this.fileTable = fileTable;
    }

    public ADTHeapInterface<Value> getHeap() {
        return this.heap;
    }

    public void setHeap(ADTHeapInterface<Value> heap) {
        this.heap = heap;
    }

    public MyToySemaphoreInterface<Triplet> getToySemaphoreTable() {
        return this.toySemaphoreTable;
    }

    public void setToySemaphoreTable(MyToySemaphoreInterface<Triplet> toySemaphoreTable) {
        this.toySemaphoreTable = toySemaphoreTable;
    }

    public Boolean isNotCompleted(){return !this.exeStack.isEmpty();}


    public ProgramState oneStep() throws InterpreterException {
        if(this.exeStack.isEmpty())
            throw new InterpreterException("prgstate stack is empty");
        Statement currentStatement = this.exeStack.pop();
        return currentStatement.execute(this);
    }
    public void typeCheck() throws InterpreterException{
        originalProgram.typecheck(new ADTDictionary<>());
    }
    public Integer getId_thread() {
        return this.id;
    }
    @Override
    public String toString() {
        return ">>> ProgramState: " + "\n" +
                "* exeStack: \n" + exeStack.toString() + "\n" +
                "* symbolTable: \n" + symbolTable + "\n" +
                "* out: " + out + "\n" +
                "* fileTable=" + fileTable.toString() + "\n" +
                "* heap: " + heap.toString() + "\n"+
                "* toySemaphoreTable: " + toySemaphoreTable.toString() + "\n";
    }
}
