package repository;

import model.ProgramState;
import model.exceptions.InterpreterException;

import java.util.List;

public interface RepositoryInterface {
    void addProgram(ProgramState state);
    void logProgramStateExecution(ProgramState state) throws InterpreterException;
    List<ProgramState> getProgramList();
    void setProgramList(List<ProgramState> list);
    ProgramState getProgramStateWithId(int currentId);
}
