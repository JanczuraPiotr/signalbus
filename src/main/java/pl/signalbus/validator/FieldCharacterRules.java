package pl.signalbus.validator;

import java.util.regex.Pattern;

public final class FieldCharacterRules {

    private static final Pattern NAME = Pattern.compile("[a-zA-Z0-9_]+");
    // TODO Dopracować filtrowanie wejścia dla pól opisowych - może jest coś z Vaadin
    private static final Pattern DESCRIPTION = Pattern.compile("[a-zA-Z0-9ąćęłńóśźżĄĆĘŁŃÓŚŹŻ :;_.,+*/\\-\\t\\n\\r]*");

    private FieldCharacterRules() {
    }

    public static boolean hasValidNameCharacters(String value) {
        return value != null && NAME.matcher(value).matches();
    }

    public static boolean hasValidDescriptionCharacters(String value) {
        return value == null || DESCRIPTION.matcher(value).matches();
    }
}