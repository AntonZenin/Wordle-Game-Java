package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.core.GameSettings;
import academy.fiveletters.dictionary.Dictionary;
import academy.fiveletters.dictionary.DictionaryLoader;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: словарь. */
@DisplayName("MR1. Словарь")
class DictionaryTest {

    private static final int MIN_WORDS = 50;

    @Test
    @DisplayName("Словарь содержит не меньше 50 слов")
    void dictionaryContainsAtLeastFiftyWords() {
        Dictionary dictionary = DictionaryLoader.loadDefault();

        assertTrue(
                dictionary.size() >= MIN_WORDS,
                "В словаре должно быть не меньше " + MIN_WORDS + " слов, а найдено " + dictionary.size());
    }

    @Test
    @DisplayName("Все слова словаря состоят ровно из 5 букв")
    void allWordsAreExactlyFiveLettersLong() {
        Dictionary dictionary = DictionaryLoader.loadDefault();

        for (String word : dictionary.words()) {
            assertEquals(GameSettings.WORD_LENGTH, word.length(), "Неверная длина слова: " + word);
        }
    }

    @Test
    @DisplayName("Пустой словарь приводит к ошибке, а не к запуску игры без слова")
    void emptyDictionaryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Dictionary(List.of()));

        String onlyComments = "# только комментарии\n\n   \n";
        assertThrows(
                IllegalArgumentException.class,
                () -> DictionaryLoader.load(new ByteArrayInputStream(onlyComments.getBytes(StandardCharsets.UTF_8))));
    }
}
