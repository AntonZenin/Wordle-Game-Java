package academy.fiveletters.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.GameSettings;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Модель партии")
class GameSessionTest {

    @Test
    @DisplayName("maxAttempts должен быть > 0")
    void nonPositiveMaxAttemptsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new GameSession("озеро", 0));
        assertThrows(IllegalArgumentException.class, () -> new GameSession("озеро", -1));
    }

    @Test
    @DisplayName("Загаданное слово должно быть из 5 букв")
    void answerMustBeFiveLettersLong() {
        assertThrows(IllegalArgumentException.class, () -> new GameSession("дом", GameSettings.MAX_ATTEMPTS));
        assertThrows(IllegalArgumentException.class, () -> new GameSession("автобус", GameSettings.MAX_ATTEMPTS));
    }

    @Test
    @DisplayName("Новая игра начинается в статусе IN_PROGRESS без попыток")
    void newSessionIsInProgress() {

        GameSession session = new GameSession("озеро", GameSettings.MAX_ATTEMPTS);

        assertEquals(GameStatus.IN_PROGRESS, session.status());
        assertEquals(0, session.attemptsUsed());
        assertTrue(session.attemptsHistory().isEmpty());
    }

    @Test
    @DisplayName("Завершённая игра не принимает новые попытки")
    void finishedSessionRejectsAttempts() {

        GameSession session = new GameSession("озеро", GameSettings.MAX_ATTEMPTS);
        session.recordAttempt("озеро");

        assertEquals(GameStatus.WIN, session.status());
        assertThrows(IllegalStateException.class, () -> session.recordAttempt("арбуз"));
    }

    @Test
    @DisplayName("После того как попытки закончились -> статус LOSE")
    void sessionIsLostAfterAllAttempts() {

        GameSession session = new GameSession("озеро", 2);
        session.recordAttempt("арбуз");
        assertEquals(GameStatus.IN_PROGRESS, session.status());

        session.recordAttempt("банан");
        assertEquals(GameStatus.LOSE, session.status());
        assertEquals(2, session.attemptsUsed());
    }
}
