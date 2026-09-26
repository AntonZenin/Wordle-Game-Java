package academy.fiveletters.game;

import academy.fiveletters.dictionary.Dictionary;
import java.util.Objects;

public final class GameService {

    private GameService() {}

    public static GameSession startGame(Dictionary dictionary, int maxAttempts, long seed) {
        Objects.requireNonNull(dictionary, "dictionary");

        String answer = WordPicker.pick(dictionary, seed);
        return new GameSession(answer, maxAttempts);
    }
}
