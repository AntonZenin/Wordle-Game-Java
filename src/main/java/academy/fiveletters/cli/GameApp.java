package academy.fiveletters.cli;

import academy.fiveletters.core.GameSettings;
import academy.fiveletters.dictionary.Dictionary;
import academy.fiveletters.game.GameService;
import academy.fiveletters.game.GameSession;
import academy.fiveletters.game.GuessResult;
import academy.fiveletters.game.PlayerStatistics;
import java.io.PrintStream;
import java.util.Optional;
import java.util.Scanner;

public final class GameApp {

    private final Dictionary dictionary;
    private final Scanner scanner;
    private final PrintStream out;
    private final Menu menu;

    private long seed;
    private final PlayerStatistics statistics = new PlayerStatistics();

    public GameApp(Dictionary dictionary, long seed, Scanner scanner, PrintStream out) {
        this.dictionary = dictionary;
        this.seed = seed;
        this.scanner = scanner;
        this.out = out;
        this.menu = new Menu(scanner, out);
    }

    public void run() {
        out.println("5 букв - угадайте слово из " + GameSettings.WORD_LENGTH + " букв.");

        while (true) {
            Optional<Menu.Choice> choice = menu.ask();
            if (choice.isEmpty()) {
                finish();
                return;
            }
            switch (choice.get()) {
                case NEW_GAME -> playOneGame();
                case STATISTICS -> out.println(ConsoleFormatter.formatStatistics(statistics));
                case EXIT -> {
                    finish();
                    return;
                }
            }
        }
    }

    private void finish() {
        if (statistics.gamesPlayed() > 0) {
            out.println(ConsoleFormatter.formatStatistics(statistics));
        }
        out.println("До встречи!");
    }

    private void playOneGame() {
        GameSession session = GameService.startGame(dictionary, GameSettings.MAX_ATTEMPTS, seed);
        seed++;

        out.println();
        out.println("Новая партия, попыток " + session.maxAttempts());

        while (!session.isFinished()) {
            out.println("Ваше слово: ");
            if (!scanner.hasNextLine()) {
                return;
            }

            GuessResult result = GameService.applyGuess(session, scanner.nextLine());
            switch (result) {
                case GuessResult.Accepted accepted -> {
                    out.println(ConsoleFormatter.formatAttempt(accepted));
                    if (!session.isFinished()) {
                        out.println(ConsoleFormatter.formatAttemptsLeft(accepted.attemptsLeft()));
                    }
                }
                case GuessResult.Rejected rejected -> {
                    out.println(ConsoleFormatter.formatError(rejected.error()));
                }
            }
        }
        out.println(ConsoleFormatter.formatOutcome(session));
        statistics.record(session);
    }
}
