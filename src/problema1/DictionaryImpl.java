package problema1;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

public class DictionaryImpl implements Dictionary {

    private Map<String, List<String>> words;

    public DictionaryImpl() {
        words = new HashMap<>();
    }

    @Override
    public void defineWord(String word, String definition) {

        if (!words.containsKey(word)) {
            words.put(word, new ArrayList<>());
        }

        words.get(word).add(definition);
    }

    @Override
    public List<String> getDefinitions(String word)
            throws NotDefinedException {

        if (!words.containsKey(word)) {
            throw new NotDefinedException("Word not defined");
        }

        return words.get(word);
    }
}