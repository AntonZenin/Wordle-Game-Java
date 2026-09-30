package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import academy.fiveletters.core.GameSettings;
import academy.fiveletters.dictionary.Dictionary;
import academy.fiveletters.dictionary.DictionaryLoader;
import academy.fiveletters.game.GameService;
import academy.fiveletters.game.GameSession;
import academy.fiveletters.game.GuessError;
import academy.fiveletters.game.GuessResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** Обязательные тесты: валидация ввода. */
@DisplayName("MR2. Валидация ввода")
class GuessValidationTest {

    private static final Dictionary DICTIONARY = DictionaryLoader.loadDefault();
    private static final String ANSWER = "озеро";

    private static GameSession newSession() {
        return new GameSession(DICTIONARY, ANSWER, GameSettings.MAX_ATTEMPTS);
    }

    private static GuessError errorOf(GameSession session, String guess) {
        GuessResult result = GameService.applyGuess(session, guess);
        return assertInstanceOf(GuessResult.Rejected.class, result).error();
    }

    @ParameterizedTest
    @ValueSource(strings = {"дом", "домики", ""})
    @DisplayName("Слово не из 5 букв отклоняется: \"{0}\"")
    void wordOfWrongLengthIsRejected(String guess) {
        assertEquals(GuessError.WRONG_LENGTH, errorOf(newSession(), guess));
    }

    @ParameterizedTest
    @ValueSource(strings = {"дом12", "дом!!", "до ма"})
    @DisplayName("Ввод с не-буквами отклоняется: \"{0}\"")
    void nonLetterInputIsRejected(String guess) {
        assertEquals(GuessError.NOT_LETTERS, errorOf(newSession(), guess));
    }

    @Test
    @DisplayName("Слово, которого нет в словаре, отклоняется")
    void wordOutsideDictionaryIsRejected() {
        assertEquals(GuessError.NOT_IN_DICTIONARY, errorOf(newSession(), "ааааа"));
    }

    @Test
    @DisplayName("Некорректный ввод не тратит попытку")
    void invalidInputDoesNotConsumeAttempt() {

        GameSession session = newSession();
        GameService.applyGuess(session, "дом");
        GameService.applyGuess(session, "дом12");
        GameService.applyGuess(session, "ааааа");

        assertEquals(0, session.attemptsUsed(), "Некорректный ввод не должен тратить попытки");
        assertEquals(GameSettings.MAX_ATTEMPTS, session.attemptsLeft());
        assertEquals(0, session.attemptsHistory().size());
    }

    @Test
    @DisplayName("Ввод не зависит от регистра: \"ОЗЕРО\" и \"озеро\" обрабатываются одинаково")
    void inputIsCaseInsensitive() {
        GuessResult upper = GameService.applyGuess(newSession(), "ОЗЕРО");
        GuessResult lower = GameService.applyGuess(newSession(), "озеро");

        assertEquals(upper, lower, "Регистр не должен влиять не рез-т");
        assertInstanceOf(GuessResult.Accepted.class, upper);
    }
}
