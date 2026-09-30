package academy.fiveletters.cli;

import java.util.Optional;

public record CliArguments(Optional<Long> seed, Optional<String> answer, Optional<String> guess) {

    private static final String SEED_OPTION = "--seed";
    private static final String ANSWER_OPTION = "--answer";
    private static final String GUESS_OPTION = "--guess";
    private static final String CHECK_COMMAND = "check";

    public static CliArguments parse(String[] args) {
        Optional<Long> seed = Optional.empty();
        Optional<String> answer = Optional.empty();
        Optional<String> guess = Optional.empty();

        for (int i = 0; i < args.length - 1; i++) {
            switch (args[i]) {
                case SEED_OPTION -> seed = parseSeed(args[i + 1]);
                case ANSWER_OPTION -> answer = Optional.of(args[i + 1]);
                case GUESS_OPTION -> guess = Optional.of(args[i + 1]);
                default -> {}
            }
        }
        return new CliArguments(seed, answer, guess);
    }

    public static boolean isCheckMode(String[] args) {
        return args.length > 0 && CHECK_COMMAND.equals(args[0]);
    }

    private static Optional<Long> parseSeed(String value) {
        try {
            return Optional.of(Long.parseLong(value));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }
}
