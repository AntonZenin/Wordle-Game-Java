package academy.fiveletters.mandatory.mr3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.support.CliRunner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: меню и режим автопроверки. */
@DisplayName("MR3. Меню и детерминированный режим")
class MenuTest {

    private static final String NEW_LINE = System.lineSeparator();

    private static String input(String... lines) {
        return String.join(NEW_LINE, lines) + NEW_LINE;
    }

    private static int countOccurrences(String text, String fragment) {
        int count = 0;
        int index = text.indexOf(fragment);
        while (index >= 0) {
            count++;
            index = text.indexOf(fragment, index + fragment.length());
        }
        return count;
    }

    @Test
    @DisplayName("Некорректный пункт меню не роняет программу")
    void invalidMenuChoiceDoesNotCrash() {
        CliRunner.Result result = CliRunner.runWithInput(input("абвгд", "999", "", "2"), "--seed", "42");
        assertEquals(0, result.exitCode());
        assertTrue(result.stdout().contains("Неверный пункт"));
        assertTrue(result.stdout().contains("До встречи"));
    }

    @Test
    @DisplayName("Можно сыграть несколько партий подряд без перезапуска")
    void severalGamesInARow() {
        String sixWords = String.join(NEW_LINE, "арбуз", "банан", "вагон", "гараж", "дамба", "забор");
        CliRunner.Result result = CliRunner.runWithInput(input("1", sixWords, "1", sixWords, "2"), "--seed", "42");
        assertEquals(0, result.exitCode());
        assertEquals(2, countOccurrences(result.stdout(), "Новая партия"));
        assertTrue(result.stdout().contains("До встречи"));
    }

    @Test
    @DisplayName("Детерминированный режим даёт предсказуемый вывод для автопроверки")
    void deterministicModeProducesPredictableOutput() {
        CliRunner.Result first = CliRunner.run("check", "--answer", "озеро", "--guess", "арбуз");
        CliRunner.Result second = CliRunner.run("check", "--answer", "озеро", "--guess", "арбуз");

        assertEquals(0, first.exitCode());
        assertTrue(first.stdout().contains("❌🟡❌❌🟡 арбуз"));
        assertEquals(first.stdout(), second.stdout());
    }
}
