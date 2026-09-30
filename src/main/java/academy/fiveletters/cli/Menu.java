package academy.fiveletters.cli;

import java.io.PrintStream;
import java.util.Optional;
import java.util.Scanner;

public final class Menu {
    public enum Choice {
        NEW_GAME,

        STATISTICS,

        EXIT
    }

    private static final String NEW_GAME_COMMAND = "1";
    private static final String EXIT_COMMAND = "2";
    private static final String STATISTICS_COMMAND = "3";

    private final Scanner scanner;
    private final PrintStream out;

    public Menu(Scanner scanner, PrintStream out) {
        this.scanner = scanner;
        this.out = out;
    }

    public Optional<Choice> ask() {
        while (true) {
            out.println();
            out.println("Меню:");
            out.println(" " + NEW_GAME_COMMAND + " - новая игра");
            out.println(" " + EXIT_COMMAND + " - выход");
            out.println(" " + STATISTICS_COMMAND + " - статистика");
            out.print("Выберите пункт: ");

            if (!scanner.hasNextLine()) {
                return Optional.empty();
            }

            String line = scanner.nextLine().strip();
            switch (line) {
                case NEW_GAME_COMMAND -> {
                    return Optional.of(Choice.NEW_GAME);
                }
                case EXIT_COMMAND -> {
                    return Optional.of(Choice.EXIT);
                }
                case STATISTICS_COMMAND -> {
                    return Optional.of(Choice.STATISTICS);
                }
                default ->
                    out.println("Неверный пункт, введите " + NEW_GAME_COMMAND + ", " + EXIT_COMMAND + " или "
                            + STATISTICS_COMMAND);
            }
        }
    }
}
