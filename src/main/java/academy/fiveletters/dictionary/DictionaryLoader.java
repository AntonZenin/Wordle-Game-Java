package academy.fiveletters.dictionary;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class DictionaryLoader {
    private static final String DEFAULT_RESOURCE = "/dictionary.txt";
    private static final String COMMENT_PREFIX = "#";

    private DictionaryLoader() {}

    public static Dictionary loadDefault() {
        return load(DEFAULT_RESOURCE);
    }

    public static Dictionary load(String resourceName) {
        Objects.requireNonNull(resourceName, "resourceName");

        try (InputStream in = DictionaryLoader.class.getResourceAsStream(resourceName)) {
            if (in == null) {
                throw new IllegalArgumentException("Не найден файл словаря: " + resourceName);
            }
            return load(in);
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось прочитать словарь: " + resourceName, e);
        }
    }

    public static Dictionary load(InputStream in) throws IOException {
        Objects.requireNonNull(in, "in");
        List<String> words = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
        String line = reader.readLine();

        while (line != null) {
            String trimmed = line.strip();
            if (!trimmed.isEmpty() && !trimmed.startsWith(COMMENT_PREFIX)) {
                words.add(trimmed);
            }
            line = reader.readLine();
        }
        return new Dictionary(words);
    }
}
