package pl.signalbus.validator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FieldCharacterRulesTest {

    @Test
    void acceptsOnlyAsciiLettersDigitsAndUnderscoresInNames() {
        assertTrue(FieldCharacterRules.hasValidNameCharacters("aZ09_"));
        assertFalse(FieldCharacterRules.hasValidNameCharacters("a b"));
        assertFalse(FieldCharacterRules.hasValidNameCharacters("a-"));
        assertFalse(FieldCharacterRules.hasValidNameCharacters("ąb"));
        assertFalse(FieldCharacterRules.hasValidNameCharacters("a\t"));
    }

    @Test
    void acceptsOnlySpecifiedCharactersInDescriptions() {
        assertTrue(FieldCharacterRules.hasValidDescriptionCharacters(null));
        assertTrue(FieldCharacterRules.hasValidDescriptionCharacters(""));
        assertTrue(FieldCharacterRules.hasValidDescriptionCharacters("aZ09_.,\t\n"));
        assertFalse(FieldCharacterRules.hasValidDescriptionCharacters("a b"));
        assertFalse(FieldCharacterRules.hasValidDescriptionCharacters("ąb"));
        assertFalse(FieldCharacterRules.hasValidDescriptionCharacters("a\r"));
        assertFalse(FieldCharacterRules.hasValidDescriptionCharacters("a;"));
    }
}