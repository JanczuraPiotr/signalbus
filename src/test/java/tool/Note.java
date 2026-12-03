package tool;

import org.junit.jupiter.api.Assumptions;
import org.springframework.boot.ansi.AnsiColor;
import org.springframework.boot.ansi.AnsiOutput;

import java.util.ArrayList;
import java.util.List;

public interface Note {

    default void todo(String message) {
        todo(message, (String[]) null);
    }

    default void todo(String message, String... reasons) {
        printTask(AnsiColor.BRIGHT_YELLOW, AnsiColor.GREEN, message, reasons);
    }

    default void fail(String message) {
        fail(message, (String[]) null);
    }

    default void fail(String message, String... reasons) {
        printTask(AnsiColor.RED, AnsiColor.BRIGHT_MAGENTA, message, reasons);
    }

    private static void printTask(AnsiColor titleColor, AnsiColor reasonColor, String message, String[] reasons) {
        AnsiOutput.setEnabled(AnsiOutput.Enabled.ALWAYS);

        List<Object> elements = new ArrayList<>();
        elements.add(titleColor);
        elements.add(message);
        if (reasons != null) {
            for (String reason : reasons) {
                elements.add(reasonColor);
                elements.add("\n\t" + reason);
            }
        }
        String output = AnsiOutput.toString(elements.toArray());
        System.err.println(output.replace("\n", "\u001b[K\n") + "\u001b[K");

        Assumptions.abort();
    }
}
