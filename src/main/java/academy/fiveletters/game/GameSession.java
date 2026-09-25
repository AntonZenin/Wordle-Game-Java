package academy.fiveletters.game;

import academy.fiveletters.core.GameSettings;
import academy.fiveletters.core.Words;
import academy.fiveletters.dictionary.Dictionary;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class GameSession {
    private final Dictionary dictionary;
    private final String answer;
    private final int maxAttempts;
    private final List<String> attemptsHistory = new ArrayList<>();

    private GameStatus status = GameStatus.IN_PROGRESS;

    public GameSession(Dictionary dictionary, String answer, int maxAttempts) {
        Objects.requireNonNull(answer, "answer");

        String normalized = Words.normalize(answer);
        if (normalized.length() != GameSettings.WORD_LENGTH) {
            throw new IllegalArgumentException(
                    "Слово должно состоять из " + GameSettings.WORD_LENGTH + " букв: " + answer);
        }
        if (!dictionary.contains(normalized)) {
            throw new IllegalArgumentException("Загаданного слова нет в словаре: " + answer);
        }
        if (maxAttempts <= 0) {
            throw new IllegalArgumentException("maxAttempts должно быть > 0");
        }
        this.dictionary = dictionary;
        this.answer = normalized;
        this.maxAttempts = maxAttempts;
    }

    public boolean allowsWord(String word) {
        return dictionary.contains(word);
    }

    public String answer() {
        return answer;
    }

    public int maxAttempts() {
        return maxAttempts;
    }

    public int attemptsUsed() {
        return attemptsHistory.size();
    }

    public int attemptsLeft() {
        return maxAttempts - attemptsUsed();
    }

    public List<String> attemptsHistory() {
        return List.copyOf(attemptsHistory);
    }

    public GameStatus status() {
        return status;
    }

    public boolean isFinished() {
        return status != GameStatus.IN_PROGRESS;
    }

    public void recordAttempt(String guess) {
        Objects.requireNonNull(guess, "guess");
        if (isFinished()) {
            throw new IllegalStateException("Игра уже завершена со статусом " + status);
        }

        String normalized = Words.normalize(guess);
        attemptsHistory.add(normalized);

        if (normalized.equals(answer)) {
            status = GameStatus.WIN;
        } else if (attemptsUsed() >= maxAttempts) {
            status = GameStatus.LOSE;
        }
    }
}
