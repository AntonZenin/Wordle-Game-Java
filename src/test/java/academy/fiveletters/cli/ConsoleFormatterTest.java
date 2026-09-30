package academy.fiveletters.cli;

import static academy.fiveletters.game.LetterStatus.ABSENT;
import static academy.fiveletters.game.LetterStatus.CORRECT;
import static academy.fiveletters.game.LetterStatus.PRESENT;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import academy.fiveletters.dictionary.Dictionary;
import academy.fiveletters.dictionary.DictionaryLoader;
import academy.fiveletters.game.GameService;
import academy.fiveletters.game.GameSession;
import academy.fiveletters.game.GuessError;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Формат вывода")
class ConsoleFormatterTest {
    private static final Dictionary DICTIONARY = DictionaryLoader.loadDefault();

    @Test
    @DisplayName("Статусы букв превращаются в строку значков")
    void statusesAreRendered() {
        assertEquals("❌🟡❌❌🟡", ConsoleFormatter.renderStatuses(List.of(ABSENT, PRESENT, ABSENT, ABSENT, PRESENT)));
        assertEquals("✅✅✅✅✅", ConsoleFormatter.renderStatuses(List.of(CORRECT, CORRECT, CORRECT, CORRECT, CORRECT)));
    }

    @Test
    @DisplayName("Строка остатка попыток соответствует формату")
    void attemptsLeftIsFormatted() {
        assertEquals("Осталось попыток: 5", ConsoleFormatter.formatAttemptsLeft(5));
    }

    @Test
    @DisplayName("Победа и поражение выводятся по формату из задания")
    void outcomeIsFormatted() {
        GameSession won = new GameSession(DICTIONARY, "озеро", 6);
        GameService.applyGuess(won, "озеро");
        assertEquals("Победа! Слово угадано за 1 попытки", ConsoleFormatter.formatOutcome(won));

        GameSession lost = new GameSession(DICTIONARY, "озеро", 1);
        GameService.applyGuess(lost, "арбуз");
        assertEquals("Неудача. Загаданное слово: озеро", ConsoleFormatter.formatOutcome(lost));
    }

    @Test
    @DisplayName("Незавершённая партия не форматируется как результат")
    void unfinishedGameIsRejected() {
        GameSession session = new GameSession(DICTIONARY, "озеро", 6);
        assertThrows(IllegalArgumentException.class, () -> ConsoleFormatter.formatOutcome(session));
    }

    @Test
    @DisplayName("Каждая причина отказа имеет своё сообщение")
    void everyErrorHasMessage() {
        for (GuessError error : GuessError.values()) {
            assertEquals(1, ConsoleFormatter.formatError(error).lines().count());
        }
    }
}
