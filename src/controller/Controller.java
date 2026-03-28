package controller;


import model.ADTs.*;
import model.Triplet;
import model.exceptions.InterpreterException;
import model.ProgramState;
import model.statement.Statement;
import model.value.RefValue;
import model.value.StringValue;
import model.value.Value;
import repository.RepositoryInterface;

import java.io.BufferedReader;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Controller {
    private RepositoryInterface repo;
    boolean displayFlag;
    private ExecutorService executor;

    public Controller(RepositoryInterface repo) {
        this.repo = repo;
        this.displayFlag = false;
    }


    public List<Integer> getAllIdsThread() {
        return this.repo.getProgramList().stream().map(ProgramState::getId_thread).collect(Collectors.toList());
    }

    public List<ProgramState> getAllPrograms(){
        return this.repo.getProgramList();
    }

    public void addProgram (ProgramState newProgram){
        this.repo.addProgram(newProgram);
    }


    public List<ProgramState> removeCompletedPrograms(List<ProgramState> inputProgramList) {
        return inputProgramList.stream().filter(ProgramState::isNotCompleted).collect(Collectors.toList());
    }

    public String displayState(ProgramState state) {
        return state.toString();
    }

    public void setDisplayAll(Boolean flag) {
        this.displayFlag = flag;
    }

    public void allSteps() throws InterpreterException{
        this.executor = Executors.newFixedThreadPool(2);
        List<ProgramState> prgList = removeCompletedPrograms(repo.getProgramList());
        while(prgList.size() > 0){
            conservativeGarbageCollector(prgList);
            oneStepForAllPrg(prgList);
            prgList = removeCompletedPrograms(repo.getProgramList());
        }
        executor.shutdownNow();
        repo.setProgramList(prgList);
    }

    public void oneStepForAllPrgGUI() throws InterpreterException{
        this.executor= Executors.newFixedThreadPool(2);
        List<ProgramState> prgList=removeCompletedPrograms(repo.getProgramList());
        repo.setProgramList(prgList);
        if(prgList.size() == 0)
            throw new InterpreterException("Program is done!");
        conservativeGarbageCollector(prgList);
        oneStepForAllPrg(prgList);
        executor.shutdown();
    }

    public void oneStepForAllPrg(List<ProgramState> programList) throws InterpreterException {
        programList.forEach(state -> {
            try {
                this.repo.logProgramStateExecution(state);
            } catch (InterpreterException exception) {
                exception.printStackTrace();
            }
        });

        List<Callable<ProgramState>> callList = programList.stream()
                .map((ProgramState p)->(Callable<ProgramState>)(p::oneStep))
                .collect(Collectors.toList());

        try {
            List<ProgramState> newProgramList = executor.invokeAll(callList).stream()
                    .map(future -> {
                        try {
                            return future.get();
                        } catch (InterruptedException | ExecutionException e) {
                            System.out.println(e.getMessage());
                        }
                        return null;
                    })
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
            programList.addAll(newProgramList);
        } catch (InterruptedException e) {
            throw new InterpreterException(e.getMessage());
        }

        programList.forEach(prg -> {
            try {
                this.repo.logProgramStateExecution(prg);
            } catch (InterpreterException exception) {
                exception.printStackTrace();
            }
        });

        this.repo.setProgramList(programList);
    }


    private void conservativeGarbageCollector(List<ProgramState> programStateList) {
        var heap = Objects.requireNonNull(
                programStateList.stream()
                        .map(p -> getAddressesFromHeapAndSymbolTable(
                                p.getSymbolTable().valuesAsCollection(),
                                p.getHeap().valuesAsCollection()))
                        .map(Collection::stream)
                        .reduce(Stream::concat).orElse(null)).collect(Collectors.toList());

        programStateList.forEach(programState -> programState.getHeap().setHeap(
                safeGarbageCollector(heap, programStateList.get(0).getHeap().getHeap())
        ));
    }


    private Map<Integer, Value> safeGarbageCollector(List<Integer> addresses, Map<Integer, Value> heap) {
        return heap.entrySet().stream()
                .filter(e -> addresses.contains(e.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    //safe
    private List<Integer> getAddressesFromHeapAndSymbolTable(Collection<Value> symbolTableValue, Collection<Value> heap) {
        return Stream.concat(
                heap.stream()
                        .filter(v -> v instanceof RefValue)
                        .map(v -> {RefValue v1 = (RefValue) v; return v1.getAddress();}),
                symbolTableValue.stream()
                        .filter(v -> v instanceof RefValue)
                        .map(v -> {RefValue v1 = (RefValue) v; return v1.getAddress();})
        ).collect(Collectors.toList());
    }

    public void typeCheck() throws InterpreterException {
        this.repo.getProgramList().get(0).typeCheck();
    }

    //unsafe
//    private List<Integer> getAddressesFromSymbolTable(Collection<Value> symbolTableValues) {
//        return symbolTableValues.stream()
//                .filter(v ->v instanceof RefValue)
//                .map(v -> {RefValue v1 = (RefValue) v; return v1.getAddress();})
//                .collect(Collectors.toList());
//    }

    public ADTListInterface<Value> getOutGUI() {return this.getAllPrograms().get(0).getOut();}
    public ADTDictionaryInterface<StringValue, BufferedReader> getFileTableGUI() {return this.getAllPrograms().get(0).getFileTable();}
    public ADTHeapInterface<Value> getHeapTableGUI() {return this.getAllPrograms().get(0).getHeap();}
    public MyToySemaphoreInterface<Triplet> getToySemaphoreGUI() {return this.getAllPrograms().get(0).getToySemaphoreTable();}
}