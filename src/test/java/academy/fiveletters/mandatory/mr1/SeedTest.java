package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.core.GameSettings;
import academy.fiveletters.dictionary.Dictionary;
import academy.fiveletters.dictionary.DictionaryLoader;
import academy.fiveletters.game.GameService;
import academy.fiveletters.game.GameSession;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: одинаковый seed обязан давать одинаковое загаданное слово. */
@DisplayName("MR1. Воспроизводимость по seed")
class SeedTest {

    private static final long FIXED_SEED = 42L;
    private static final int SEEDS_TO_TRY = 100;

    @Test
    @DisplayName("Одинаковый seed даёт одинаковое загаданное слово")
    void sameSeedProducesSameAnswer() {
        Dictionary dictionary = DictionaryLoader.loadDefault();
        GameSession first = GameService.startGame(dictionary, GameSettings.MAX_ATTEMPTS, FIXED_SEED);
        GameSession second = GameService.startGame(dictionary, GameSettings.MAX_ATTEMPTS, FIXED_SEED);

        assertEquals(first.answer(), second.answer(), "Один seed даёт одно слово");
    }

    @Test
    @DisplayName("Разные seed'ы дают разные слова хотя бы иногда")
    void differentSeedsProduceDifferentAnswers() {
        Dictionary dictionary = DictionaryLoader.loadDefault();

        Set<String> answers = new HashSet<>();
        for (long seed = 0; seed < SEEDS_TO_TRY; seed++) {
            answers.add(GameService.startGame(dictionary, GameSettings.MAX_ATTEMPTS, seed)
                    .answer());
        }

        assertTrue(answers.size() > 1, "На " + SEEDS_TO_TRY + " разных seeds выпало одно слово");
    }
}
