package academy.fiveletters.cli;

import academy.fiveletters.core.Words;
import academy.fiveletters.dictionary.Dictionary;
import academy.fiveletters.game.GameService;
import academy.fiveletters.game.GameSession;
import academy.fiveletters.game.GuessResult;
import java.io.PrintStream;

public final class CheckMode {
    private CheckMode() {}

    public static int run(Dictionary dictionary, CliArguments arguments, PrintStream out) {
        if (arguments.answer().isEmpty() || arguments.guess().isEmpty()) {
            out.println("Использование: check --answer <слово> --guess <слово>");
            return 1;
        }

        String answer = Words.normalize(arguments.answer().get());
        if (!dictionary.contains(answer)) {
            out.println("Загаданного слова нет в словаре: " + answer);
            return 1;
        }

        GameSession session = new GameSession(dictionary, answer, 1);
        GuessResult result = GameService.applyGuess(session, arguments.guess().get());

        switch (result) {
            case GuessResult.Accepted accepted -> out.println(ConsoleFormatter.formatAttempt(accepted));
            case GuessResult.Rejected rejected -> out.println(ConsoleFormatter.formatError(rejected.error()));
        }
        return 0;
    }
}
