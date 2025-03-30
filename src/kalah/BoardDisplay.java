package kalah;

import com.qualitascorpus.testsupport.IO;

/**
 * Handles the display and printing of the Kalah game board.
 */
public class BoardDisplay {
    private final Board board;

    /**
     * Creates a new BoardDisplay.
     * @param board the game board to display
     */
    public BoardDisplay(Board board) {
        this.board = board;
    }

    /**
     * Prints the current state of the board, displaying player houses and stores.
     * @param io the given IO library used to display messages and handle input
     */
    public void print(final IO io) {
        io.println("+----+-------+-------+-------+-------+-------+-------+----+");
        // ---- TOP ROW ----
        io.print("| P2 |");

        // Print P2 houses
        for (int i = board.getP2StoreIndex() - 1; i > board.getP1StoreIndex(); i--) {
            io.print(" " + (i - board.getNumHouses()) + "[" + formatPit(i) + "] |");
        }

        // Print P1's store seeds
        io.println(" " + formatPit(board.getP1StoreIndex()) + " |");
        io.println("|    |-------+-------+-------+-------+-------+-------|    |");

        // ---- BOTTOM ROW ----
        io.print("| " + formatPit(board.getP2StoreIndex()) + " |");

        // Print P1 houses
        for (int i = 0; i < board.getP1StoreIndex(); i++) {
            io.print(" " + (i + 1) + "[" + formatPit(i) + "] |");
        }

        io.println(" P1 |");

        io.println("+----+-------+-------+-------+-------+-------+-------+----+");
    }

    /**
     * Formats the value stored in a pit at the specified index as a two-character wide string.
     * @param pitIndex the index of the pit to format
     * @return the formatted string representation of the pit's value (i.e 2 = ' 2', 10 = '10')
     */
    private String formatPit(final int pitIndex) {
        return String.format("%2d", board.getPitSeeds(pitIndex));
    }
} 