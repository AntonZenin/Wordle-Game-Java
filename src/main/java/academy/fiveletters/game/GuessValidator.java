package academy.fiveletters.game;

import academy.fiveletters.GameSettings;
import academy.fiveletters.Words;
import java.util.Optional;

public final class GuessValidator {
    private GuessValidator() {}

    public static Optional<GuessError> validate(GameSession session, String normalizedGuess) {
        if (session.isFinished()) {
            return Optional.of(GuessError.GAME_FINISHED);
        }
        if (normalizedGuess.length() != GameSettings.WORD_LENGTH) {
            return Optional.of(GuessError.WRONG_LENGTH);
        }
        if (!Words.isAllLetters(normalizedGuess)) {
            return Optional.of(GuessError.NOT_LETTERS);
        }
        if (!session.dictionary().contains(normalizedGuess)) {
            return Optional.of(GuessError.NOT_IN_DICTIONARY);
        }
        return Optional.empty();
    }
}
