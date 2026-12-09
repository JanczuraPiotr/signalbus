package pl.signalbus;

import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.TestPlan;
import tool.Note;

import java.util.concurrent.atomic.AtomicBoolean;

public class TodoSummaryListener implements TestExecutionListener {

    private final AtomicBoolean hasAnyFailure = new AtomicBoolean(false);

    @Override
    public void testPlanExecutionStarted(TestPlan testPlan) {
        hasAnyFailure.set(false);
        Note.COLLECTED_TODOS.clear();
    }

    @Override
    public void executionFinished(TestIdentifier testIdentifier, TestExecutionResult testExecutionResult) {
        if (testExecutionResult.getStatus() == TestExecutionResult.Status.FAILED) {
            hasAnyFailure.set(true);
        }
    }

    @Override
    public void testPlanExecutionFinished(TestPlan testPlan) {
        if (!hasAnyFailure.get() && !Note.COLLECTED_TODOS.isEmpty()) {
            System.err.println("\r\u001B[2K\n=== ZADANIA DO ZROBIENIA (TODO) ===");
            Note.COLLECTED_TODOS.forEach(System.err::println);
        }
        Note.COLLECTED_TODOS.clear();
    }
}