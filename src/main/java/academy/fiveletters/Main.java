package academy.fiveletters;

import academy.fiveletters.cli.CheckMode;
import academy.fiveletters.cli.CliArguments;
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

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    private Main() {}

    public static void main(String[] args) {
        LOG.debug("Аргументы запуска: {}", String.join(" ", args));

        Dictionary dictionary = DictionaryLoader.loadDefault();
        CliArguments arguments = CliArguments.parse(args);
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);

        if (CliArguments.isCheckMode(args)) {
            System.exit(CheckMode.run(dictionary, arguments, out));
        }

        long seed = arguments.seed().orElseGet(System::nanoTime);
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        new GameApp(dictionary, seed, scanner, out).run();
        // TODO add this project to my GitHub with the history of all commits
    }
}
