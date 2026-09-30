package academy.fiveletters.game;

import java.util.List;

public sealed interface GuessResult {
    record Accepted(String guess, List<LetterStatus> statuses, GameStatus status, int attemptsLeft)
            implements GuessResult {}

    record Rejected(GuessError error) implements GuessResult {}
}
