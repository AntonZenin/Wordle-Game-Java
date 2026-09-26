package academy.fiveletters.cli;

import academy.fiveletters.core.GameSettings;
import academy.fiveletters.game.GameSession;
import academy.fiveletters.game.GuessError;
import academy.fiveletters.game.GuessResult;
import academy.fiveletters.game.LetterStatus;
import java.util.List;

public final class ConsoleFormatter {

    private static final String CORRECT_MARK = "✅";
    private static final String PRESENT_MARK = "🟡";
    private static final String ABSENT_MARK = "❌";

    private ConsoleFormatter() {}

    public static String formatAttempt(GuessResult.Accepted accepted) {
        return renderStatuses(accepted.statuses()) + " " + accepted.guess();
    }

    public static String formatAttemptsLeft(int attemptsLeft) {
        return "Осталось попыток: " + attemptsLeft;
    }

    public static String formatOutcome(GameSession session) {
        return switch (session.status()) {
            case WIN -> "Победа! Слово угадано за " + session.attemptsUsed() + " попытки";
            case LOSE -> "Неудача. Загаданное слово: " + session.answer();
            case IN_PROGRESS -> throw new IllegalArgumentException("Партия ещё не завершена");
        };
    }

    public static String formatError(GuessError error) {
        return switch (error) {
            case WRONG_LENGTH -> "Нужно ровно " + GameSettings.WORD_LENGTH + " букв. Попытка не потрачена.";
            case NOT_LETTERS -> "Только русские буквы, без цифр и знаков. Попытка не потрачена.";
            case NOT_IN_DICTIONARY -> "Такого слова нет в словаре. Попытка не потрачена.";
            case GAME_FINISHED -> "Партия уже заверешена";
        };
    }

    public static String renderStatuses(List<LetterStatus> statuses) {
        StringBuilder result = new StringBuilder();
        for (LetterStatus status : statuses) {
            result.append(
                    switch (status) {
                        case CORRECT -> CORRECT_MARK;
                        case PRESENT -> PRESENT_MARK;
                        case ABSENT -> ABSENT_MARK;
                    });
        }
        return result.toString();
    }
}
