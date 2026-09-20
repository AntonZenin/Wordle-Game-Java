package academy.fiveletters.dictionary;

import academy.fiveletters.GameSettings;
import academy.fiveletters.Words;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

public final class Dictionary {

    private final List<String> words;

    public Dictionary(Collection<String> words) {
        Objects.requireNonNull(words, "words");

        List<String> normalized = new ArrayList<>(words.size());
        for (String word : words) {
            normalized.add(normalize(word));
        }
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("Словарь пустой");
        }
        this.words = List.copyOf(normalized);
    }

    public int size() {
        return words.size();
    }

    public List<String> words() {
        return words;
    }

    public boolean contains(String word) {
        Objects.requireNonNull(word, "word");
        return words.contains(Words.normalize(word));
    }

    private static String normalize(String word) {
        String result = Words.normalize(word);

        if (result.length() != GameSettings.WORD_LENGTH) {
            throw new IllegalArgumentException(
                    "Слово должно состоять из " + GameSettings.WORD_LENGTH + " букв: " + word);
        }
        if (!Words.isAllLetters(result)) {
            throw new IllegalArgumentException("Слово должно состоять только из букв: " + word);
        }
        /*for (int i = 0; i < result.length(); i++) {
            if (!Character.isLetter(result.charAt(i))) {
                throw new IllegalArgumentException("Слово должно состоять только из букв: " + word);
            }
        }*/
        return result;
    }
}
