package academy.fiveletters.game;

import academy.fiveletters.dictionary.Dictionary;
import java.util.Objects;
import java.util.Random;

public final class WordPicker {

    private WordPicker() {}

    public static String pick(Dictionary dictionary, long seed) {
        Objects.requireNonNull(dictionary, "dictionary");

        Random random = new Random(seed);
        int index = random.nextInt(dictionary.size());
        return dictionary.words().get(index);
    }
}
