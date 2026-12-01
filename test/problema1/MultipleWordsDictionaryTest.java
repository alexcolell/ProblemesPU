package problema1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MultipleWordsDictionaryTest {

    private Dictionary dictionary;

    @BeforeEach
    void initDictionary() {
        dictionary = new DictionaryImpl();

        dictionary.defineWord("gat", "Animal feli");
        dictionary.defineWord("gat", "Eina mecanica");

        dictionary.defineWord("banc", "Entitat financera");
        dictionary.defineWord("banc", "Seient");
    }

    @Test
    void testGetDefinedWords() throws NotDefinedException {

        List<String> definitionsGat =
            dictionary.getDefinitions("gat");

        List<String> definitionsBanc =
            dictionary.getDefinitions("banc");

        assertEquals(2, definitionsGat.size());
        assertTrue(definitionsGat.contains("Animal feli"));
        assertTrue(definitionsGat.contains("Eina mecanica"));

        assertEquals(2, definitionsBanc.size());
        assertTrue(definitionsBanc.contains("Entitat financera"));
        assertTrue(definitionsBanc.contains("Seient"));
    }

    @Test
    void testUndefinedWord() {
        assertThrows(NotDefinedException.class, () -> {
            dictionary.getDefinitions("gos");
        });
    }

    @Test
    void testAddDefinition() throws NotDefinedException {

        dictionary.defineWord("gat", "Animal domestic");

        List<String> definitionsGat =
            dictionary.getDefinitions("gat");

        List<String> definitionsBanc =
            dictionary.getDefinitions("banc");

        assertEquals(3, definitionsGat.size());
        assertTrue(definitionsGat.contains("Animal feli"));
        assertTrue(definitionsGat.contains("Eina mecanica"));
        assertTrue(definitionsGat.contains("Animal domestic"));

        assertEquals(2, definitionsBanc.size());
        assertTrue(definitionsBanc.contains("Entitat financera"));
        assertTrue(definitionsBanc.contains("Seient"));
    }

    @Test
    void testDefineNewWord() throws NotDefinedException {

        dictionary.defineWord("gos", "Animal cani");

        List<String> definitionsGos =
            dictionary.getDefinitions("gos");

        List<String> definitionsGat =
            dictionary.getDefinitions("gat");

        List<String> definitionsBanc =
            dictionary.getDefinitions("banc");

        assertEquals(1, definitionsGos.size());
        assertTrue(definitionsGos.contains("Animal cani"));

        assertEquals(2, definitionsGat.size());
        assertTrue(definitionsGat.contains("Animal feli"));
        assertTrue(definitionsGat.contains("Eina mecanica"));

        assertEquals(2, definitionsBanc.size());
        assertTrue(definitionsBanc.contains("Entitat financera"));
        assertTrue(definitionsBanc.contains("Seient"));
    }
}