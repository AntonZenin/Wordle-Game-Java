package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import academy.fiveletters.core.GameSettings;
import academy.fiveletters.dictionary.Dictionary;
import academy.fiveletters.dictionary.DictionaryLoader;
import academy.fiveletters.game.GameService;
import academy.fiveletters.game.GameSession;
import academy.fiveletters.game.GameStatus;
import academy.fiveletters.game.GuessError;
import academy.fiveletters.game.GuessResult;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: завершение партии. */
@DisplayName("MR2. Победа и поражение")
class GameOutcomeTest {

    private static final Dictionary DICTIONARY = DictionaryLoader.loadDefault();
    private static final String ANSWER = "озеро";
    private static final List<String> SIX_WRONG_WORDS = List.of("арбуз", "банан", "вагон", "гараж", "дамба", "забор");

    private static GameSession newSession() {
        return new GameSession(DICTIONARY, ANSWER, GameSettings.MAX_ATTEMPTS);
    }

    @Test
    @DisplayName("Угаданное слово переводит сессию в статус WIN")
    void correctGuessWinsTheGame() {
        GameSession session = newSession();

        GuessResult result = GameService.applyGuess(session, ANSWER);

        assertEquals(GameStatus.WIN, session.status());
        assertEquals(
                GameStatus.WIN,
                assertInstanceOf(GuessResult.Accepted.class, result).status());
        assertEquals(1, session.attemptsUsed());
    }

    @Test
    @DisplayName("После 6 неудачных попыток сессия переходит в статус LOSE")
    void sixFailedAttemptsLoseTheGame() {
        GameSession session = newSession();

        for (String word : SIX_WRONG_WORDS) {
            GameService.applyGuess(session, word);
        }

        assertEquals(GameStatus.LOSE, session.status());
        assertEquals(GameSettings.MAX_ATTEMPTS, session.attemptsUsed());
        assertEquals(0, session.attemptsLeft());
    }

    @Test
    @DisplayName("При поражении показывается загаданное слово")
    void answerIsRevealedOnLoss() {
        GameSession session = newSession();

        for (String word : SIX_WRONG_WORDS) {
            GameService.applyGuess(session, word);
        }

        assertEquals(GameStatus.LOSE, session.status());
        assertEquals(ANSWER, session.answer());
    }

    @Test
    @DisplayName("Завершённая партия больше не принимает попытки")
    void finishedGameRejectsFurtherGuesses() {
        GameSession session = newSession();
        GameService.applyGuess(session, ANSWER);

        GuessResult result = GameService.applyGuess(session, "арбуз");

        assertEquals(
                GuessError.GAME_FINISHED,
                assertInstanceOf(GuessResult.Rejected.class, result).error());
        assertEquals(1, session.attemptsUsed());
    }
}
