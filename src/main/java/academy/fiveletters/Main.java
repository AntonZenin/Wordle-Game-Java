package academy.fiveletters;

import academy.fiveletters.cli.GameApp;
import academy.fiveletters.dictionary.Dictionary;
import academy.fiveletters.dictionary.DictionaryLoader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Точка входа в игру «5 букв». */
public final class Main {
    // private static final long SEED = 42L;
    private static final long SEED = 53L;

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    private Main() {}

    public static void main(String[] args) {
        LOG.debug("Аргументы запуска: {}", String.join(" ", args));

        Dictionary dictionary = DictionaryLoader.loadDefault();
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);

        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        // long seed = 42; TODO add method with seed
        new GameApp(dictionary, SEED, scanner, out).run();
        // System.out.println("«5 букв» — шаблон проекта Т-Академии.");
        // System.out.println("Игра ещё не реализована. Начни с README.");
    }
}
