package tool;

import org.junit.jupiter.api.Assumptions;
import org.springframework.boot.ansi.AnsiColor;
import org.springframework.boot.ansi.AnsiOutput;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public interface Note {

    Queue<String> COLLECTED_TODOS = new ConcurrentLinkedQueue<>();

    default void todo(String message) {
        todo(message, (String[]) null);
    }

    default void todo(String message, String... reasons) {
        printTask(AnsiColor.BRIGHT_YELLOW, AnsiColor.GREEN, message, reasons, true);
    }

    default void fail(String message) {
        fail(message, (String[]) null);
    }

    default void fail(String message, String... reasons) {
        printTask(AnsiColor.RED, AnsiColor.BRIGHT_MAGENTA, message, reasons, false);
    }

    private static void printTask(AnsiColor titleColor,
                                  AnsiColor reasonColor,
                                  String message,
                                  String[] reasons,
                                  boolean deferToEnd) {
        AnsiOutput.setEnabled(AnsiOutput.Enabled.ALWAYS);

        String callerLocation = StackWalker.getInstance()
                                           .walk(frames -> frames
                                                   .filter(frame -> !frame.getClassName().equals(Note.class.getName()))
                                                   .findFirst()
                                                   .map(frame -> {
                                                       String fullClassName = frame.getClassName();
                                                       return String.format(
                                                               "\n    %s :: %s() : %d",
                                                               fullClassName,
                                                               frame.getMethodName(),
                                                               frame.getLineNumber()
                                                       );
                                                   })
                                                   .orElse("")
                                           );

        List<Object> elements = new ArrayList<>();
        elements.add(titleColor);
        elements.add(message);

        if (!callerLocation.isEmpty()) {
            elements.add(AnsiColor.BLUE);
            elements.add(callerLocation);
        }

        if (reasons != null) {
            for (String reason : reasons) {
                elements.add(reasonColor);
                elements.add("\n\t" + reason);
            }
        }
        elements.add(AnsiColor.DEFAULT);

        String formatted = AnsiOutput.toString(elements.toArray());

        if (deferToEnd) {
            COLLECTED_TODOS.add(formatted);
        } else {
            System.err.println(formatted);
        }

        Assumptions.abort(message);
    }
}