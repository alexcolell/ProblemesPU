package problema1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

public class OneWordDictionaryTest {

    private Dictionary dictionary;

    @BeforeEach
    void initDictionary() {
        dictionary = new DictionaryImpl();
        dictionary.defineWord("gat", "Animal feli");
    }

    @Test
    void testGetDefinedWord() throws NotDefinedException {

        List<String> definitions =
            dictionary.getDefinitions("gat");

        assertEquals(1, definitions.size());
        assertTrue(definitions.contains("Animal feli"));
    }

    @Test
    void testUndefinedWord() {
        assertThrows(NotDefinedException.class, () -> {
            dictionary.getDefinitions("gos");
        });
    }

    @Test
    void testAddDefinition() throws NotDefinedException {

        dictionary.defineWord("gat", "Eina mecanica");

        List<String> definitions =
            dictionary.getDefinitions("gat");

        assertEquals(2, definitions.size());
        assertTrue(definitions.contains("Animal feli"));
        assertTrue(definitions.contains("Eina mecanica"));
    }

    @Test
    void testDefineNewWord() throws NotDefinedException {

        dictionary.defineWord("gos", "Animal cani");

        List<String> definitionsGat =
            dictionary.getDefinitions("gat");

        List<String> definitionsGos =
            dictionary.getDefinitions("gos");

        assertEquals(1, definitionsGat.size());
        assertTrue(definitionsGat.contains("Animal feli"));

        assertEquals(1, definitionsGos.size());
        assertTrue(definitionsGos.contains("Animal cani"));
    }
}