package academy.fiveletters.game;

import java.util.Arrays;
import java.util.List;

public final class LetterMatcher {
    private LetterMatcher() {}

    public static List<LetterStatus> match(String answer, String guess) {
        if (answer.length() != guess.length()) {
            throw new IllegalArgumentException("Слова разной длины: " + answer + " и " + guess);
        }
        int length = answer.length();
        LetterStatus[] statuses = new LetterStatus[length];
        Arrays.fill(statuses, LetterStatus.ABSENT);
        boolean[] consumed = new boolean[length];

        for (int i = 0; i < length; i++) {
            if (guess.charAt(i) == answer.charAt(i)) {
                statuses[i] = LetterStatus.CORRECT;
                consumed[i] = true;
            }
        }
        for (int i = 0; i < length; i++) {
            if (statuses[i] == LetterStatus.CORRECT) {
                continue;
            }
            for (int j = 0; j < length; j++) {
                if (!consumed[j] && answer.charAt(j) == guess.charAt(i)) {
                    statuses[i] = LetterStatus.PRESENT;
                    consumed[j] = true;
                    break;
                }
            }
        }
        return List.of(statuses);
    }
}
