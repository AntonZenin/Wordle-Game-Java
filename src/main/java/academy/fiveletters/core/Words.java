package academy.fiveletters.core;

import java.util.Locale;

public final class Words {
    private Words() {}

    public static String normalize(String word) {
        return word.strip().toLowerCase(Locale.ROOT);
    }

    public static boolean isAllLetters(String word) {
        return !word.isEmpty() && word.chars().allMatch(Character::isLetter);
    }
}
