package academy.fiveletters.dictionary;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public final class Dictionary {

    public static final int WORD_LENGTH = 5;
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
        return words.contains(word.strip().toLowerCase(Locale.ROOT));
    }

    private static String normalize(String word) {
        Objects.requireNonNull(word, "word");
        String result = word.strip().toLowerCase(Locale.ROOT);

        if (result.length() != WORD_LENGTH) {
            throw new IllegalArgumentException("Слово должно состоять из " + WORD_LENGTH + " букв: " + word);
        }
        for (int i = 0; i < result.length(); i++) {
            if (!Character.isLetter(result.charAt(i))) {
                throw new IllegalArgumentException("Слово должно состоять только из букв: " + word);
            }
        }
        return result;
    }
}
