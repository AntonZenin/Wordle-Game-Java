package academy.fiveletters.game;

import java.util.List;

public final class LetterMatcher {
    private LetterMatcher() {}

    public static List<LetterStatus> match(String answer, String guess) {
        if (answer.length() != guess.length()) {
            throw new IllegalArgumentException("Слова разной длины: " + answer + " и " + guess);
        }
        return List.of();
    }
}
