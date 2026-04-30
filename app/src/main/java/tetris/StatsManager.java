package tetris;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class StatsManager {

    private Map<BlockPieces, Integer> pieceCounts;
    private int score;
    private int roundNumber;
    private StringBuilder allRounds = new StringBuilder();

    public StatsManager() {
        this.roundNumber = 1;
        initRound();
    }

    // Reset everything for a new round
    public void initRound() {
        pieceCounts = new HashMap<>();
        for (BlockPieces piece : BlockPieces.values()) {
            pieceCounts.put(piece, 0);
        }
        score = 0;
    }

    // Track piece usage
    public void recordPiece(BlockPieces piece) {
        pieceCounts.put(piece, pieceCounts.get(piece) + 1);
    }

    // Update score
    public void incrementScore() {
        score++;
    }

    public int getScore() {
        return score;
    }

    // Save current round to StringBuilder, then reset for next round
    public void nextRound() {
        saveCurrentRound();
        roundNumber++;
        initRound();
    }

    public void finaliseRound(String filePath) {
        saveCurrentRound();
        writeToFile(filePath);
    }

    // Append current round data to the StringBuilder
    private void saveCurrentRound() {
        allRounds.append("Round #").append(roundNumber).append("\n");
        allRounds.append("\n");
        allRounds.append("Score: ").append(score).append("\n");
        allRounds.append("\n");
        for (BlockPieces piece : BlockPieces.values()) {
            allRounds.append(piece).append(": ").append(pieceCounts.get(piece)).append("\n");
        }
        allRounds.append("\n");
        allRounds.append("-----").append("\n");
        allRounds.append("\n");
    }

    // Write to file
    private void writeToFile(String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.print(allRounds.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
