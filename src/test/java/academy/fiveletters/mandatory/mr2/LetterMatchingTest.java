package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.fiveletters.game.LetterMatcher;
import academy.fiveletters.game.LetterStatus;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: раскраска букв. */
@DisplayName("MR2. Проверка букв")
class LetterMatchingTest {

    private static final LetterStatus HIT = LetterStatus.CORRECT;
    private static final LetterStatus MOVED = LetterStatus.PRESENT;
    private static final LetterStatus MISS = LetterStatus.ABSENT;

    @Test
    @DisplayName("Базовый случай: загадано \"озеро\", ввод \"арбуз\" -> ❌🟡❌❌🟡")
    void basicCase() {
        assertEquals(List.of(MISS, MOVED, MISS, MISS, MOVED), LetterMatcher.match("озеро", "арбуз"));
    }

    @Test
    @DisplayName("Полное совпадение: загадано \"озеро\", ввод \"озеро\" -> ✅✅✅✅✅")
    void exactMatch() {
        assertEquals(List.of(HIT, HIT, HIT, HIT, HIT), LetterMatcher.match("озеро", "озеро"));
    }

    @Test
    @DisplayName("Повторяющиеся буквы: загадано \"сорок\", ввод \"оооом\" -> ❌✅❌✅❌")
    void repeatedLettersAreNotDoubleCounted() {
        assertEquals(List.of(MISS, HIT, MISS, HIT, MISS), LetterMatcher.match("сорок", "оооом"));
    }

    @Test
    @DisplayName("Ни одна буква не подошла: все позиции ❌")
    void noMatchingLetters() {
        assertEquals(List.of(MISS, MISS, MISS, MISS, MISS), LetterMatcher.match("озеро", "штамп"));
    }
}
