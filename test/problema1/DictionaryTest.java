package problema1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

public class DictionaryTest {

    private Dictionary dictionary;

    @BeforeEach
    void initDictionary() {
        dictionary = new DictionaryImpl();
    }

    @Test
    void testEmptyDictionary() {
        assertThrows(NotDefinedException.class, () -> {
            dictionary.getDefinitions("gat");
        });
    }

    @Test 
    void testDefineNewWord() throws NotDefinedException {
        
        dictionary.defineWord("gat", "animal felí");

        List<String> definitions = dictionary.getDefinitions("gat");

        assertEquals(1, definitions.size());
        assertTrue(definitions.contains("animal felí"));

    }

    @Test 
    void testMultipleDefinitions() throws NotDefinedException{

        dictionary.defineWord("gat", "animal felí");
        dictionary.defineWord("gat", "eina mecànica");
        List<String> definitions = dictionary.getDefinitions("gat");

        assertEquals(2, definitions.size());
        assertTrue(definitions.contains("animal felí"));
        assertTrue(definitions.contains("eina mecànica"));
    }

    @Test 
    void testMultipleWords() throws NotDefinedException{

        dictionary.defineWord("gat", "animal felí");
        dictionary.defineWord("gos", "animal caní");

        List<String> definitionsGat = dictionary.getDefinitions("gat");
        List<String> definitionsGos = dictionary.getDefinitions("gos");

        assertEquals(1, definitionsGat.size());
        assertTrue(definitionsGat.contains("animal felí"));

        assertEquals(1, definitionsGos.size());
        assertTrue(definitionsGos.contains("animal caní"));
    }

    @Test 
    void testUndefinedWord() {
        
        dictionary.defineWord("gat", "animal felí");

        assertThrows(NotDefinedException.class, () -> {
            dictionary.getDefinitions("gos");
        });
    }

    @Test 
    void testIndependentDefinitions() throws NotDefinedException {
        
        dictionary.defineWord("gat", "animal felí");
        dictionary.defineWord("gos", "animal caní");

        dictionary.defineWord("gat", "eina mecànica");

        List<String> definitionsGat = dictionary.getDefinitions("gat");
        List<String> definitionsGos = dictionary.getDefinitions("gos");

        assertEquals(2, definitionsGat.size());
        assertTrue(definitionsGat.contains("animal felí"));
        assertTrue(definitionsGat.contains("eina mecànica"));

        assertEquals(1, definitionsGos.size());
        assertTrue(definitionsGos.contains("animal caní"));
    }

}