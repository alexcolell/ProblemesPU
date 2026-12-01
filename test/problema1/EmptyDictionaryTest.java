package problema1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

public class EmptyDictionaryTest {

    private Dictionary dictionary;

    @BeforeEach
    void initDictionary() {
        dictionary = new DictionaryImpl();
    }

    @Test
    void testUndefinedWord() {
        assertThrows(NotDefinedException.class, () -> {
            dictionary.getDefinitions("gat");
        });
    }

    @Test
    void testDefineNewWord() throws NotDefinedException {

        dictionary.defineWord("gat", "Animal feli");

        List<String> definitions =
            dictionary.getDefinitions("gat");

        assertEquals(1, definitions.size());
        assertTrue(definitions.contains("Animal feli"));
    }
}