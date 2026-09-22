package academy.fiveletters.game;

import academy.fiveletters.Words;
import academy.fiveletters.dictionary.Dictionary;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class GameService {

    private GameService() {}

    public static GameSession startGame(Dictionary dictionary, int maxAttempts, long seed) {
        Objects.requireNonNull(dictionary, "dictionary");

        String answer = WordPicker.pick(dictionary, seed);
        return new GameSession(dictionary, answer, maxAttempts);
    }

    // проверка попытки
    public static GuessResult applyGuess(GameSession session, String guess) {
        String normalized = Words.normalize(guess);

        Optional<GuessError> error = GuessValidator.validate(session, normalized);
        if (error.isPresent()) {
            return new GuessResult.Rejected(error.get());
        }
        List<LetterStatus> statuses = LetterMatcher.match(session.answer(), normalized);
        session.recordAttempt(normalized);

        return new GuessResult.Accepted(normalized, statuses, session.status(), session.attemptsLeft());
    }
}
