package academy.fiveletters.game;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public class PlayerStatistics {
    private static final int PERCENT = 100;

    private final List<Integer> winningAttempts = new ArrayList<>();
    private int gamesPlayed;

    public void record(GameSession session) {
        if (!session.isFinished()) {
            throw new IllegalArgumentException("Нельзя учесть незавершённую партию");
        }
        gamesPlayed++;
        if (session.status() == GameStatus.WIN) {
            winningAttempts.add(session.attemptsUsed());
        }
    }

    public int gamesPlayed() {
        return gamesPlayed;
    }

    public int wins() {
        return winningAttempts.size();
    }

    public int losses() {
        return gamesPlayed - wins();
    }

    public int winRatePercent() {
        return gamesPlayed == 0 ? 0 : wins() * PERCENT / gamesPlayed;
    }

    public OptionalInt bestResult() {
        return winningAttempts.stream().mapToInt(Integer::intValue).min();
    }

    public OptionalDouble averageWinningAttempts() {
        return winningAttempts.stream().mapToInt(Integer::intValue).average();
    }
}
