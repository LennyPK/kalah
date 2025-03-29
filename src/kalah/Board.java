package kalah;

import com.qualitascorpus.testsupport.IO;

/**
 * The Board class represents the game board for Kalah.
 * It manages the board state, seed distribution, and board display.
 * The board consists of two sides, each containing houses and a store.
 */
public class Board {
    private static final int NUM_HOUSES = 6;    // Number of houses per player
    private static final int INITIAL_SEEDS = 4; // Initial number of seeds in each house

    private final Pit[] board;
    private final Side player1Side;
    private final Side player2Side;

    /**
     * Constructs a new Board object for a two-player game.
     * Each house is initialized with a predefined number of seeds, while the stores start with zero seeds.
     */
    public Board() {
        board = new Pit[2 * NUM_HOUSES + 2]; // 2 sets of houses + 2 stores
        
        // Initialize player sides
        player1Side = new Side(1, NUM_HOUSES, INITIAL_SEEDS, 0, NUM_HOUSES);
        player2Side = new Side(2, NUM_HOUSES, INITIAL_SEEDS, NUM_HOUSES + 1, 2 * NUM_HOUSES + 1);

        // Copy pits from sides to board array
        copySideToBoard(player1Side);
        copySideToBoard(player2Side);
    }

    /**
     * Copies the pits from a side to the board array.
     *
     * @param side the side to copy from
     */
    private void copySideToBoard(final Side side) {
        // Copy houses
        for (int i = 0; i < NUM_HOUSES; i++) {
            board[side.getStartIndex() + i] = side.getHouse(i);
        }
        // Copy store
        board[side.getEndIndex()] = side.getStore();
    }

    /**
     * Prints the current state of the board, displaying player houses and stores.
     *
     * @param io the given IO library used to print the board to the command line
     */
    public void print(final IO io) {
        io.println("+----+-------+-------+-------+-------+-------+-------+----+");
        // ---- TOP ROW ----
        io.print("| P2 |");

        // Print P2 houses
        for (int i = player2Side.getEndIndex() - 1; i > player1Side.getEndIndex(); i--) {
            io.print(" " + (i - NUM_HOUSES) + "[" + formatPit(i) + "] |");
        }

        // Print P1's store seeds
        io.println(" " + formatPit(player1Side.getEndIndex()) + " |");
        io.println("|    |-------+-------+-------+-------+-------+-------|    |");

        // ---- BOTTOM ROW ----
        io.print("| " + formatPit(player2Side.getEndIndex()) + " |");

        // Print P1 houses
        for (int i = 0; i < NUM_HOUSES; i++) {
            io.print(" " + (i + 1) + "[" + formatPit(i) + "] |");
        }

        io.println(" P1 |");
        io.println("+----+-------+-------+-------+-------+-------+-------+----+");
    }

    /**
     * Formats the value stored in a pit at the specified index as a two-character wide string.
     *
     * @param pitIndex the index of the pit to format
     * @return the formatted string representation of the pit's value (i.e 2 = ' 2', 10 = '10')
     */
    private String formatPit(final int pitIndex) {
        return String.format("%2d", board[pitIndex].getSeeds());
    }

    /**
     * Checks whether the house at the specified index is empty.
     *
     * @param houseIndex the index of the house to be checked
     * @return true if the house is empty (contains 0 seeds), false otherwise
     */
    public boolean isHouseEmpty(final int houseIndex) {
        return board[houseIndex].isEmpty();
    }

    /**
     * Validates that the specified house is not empty. If the house is empty,
     * it prints a message to the console and displays the current board state.
     *
     * @param houseIndex the index of the house to be validated
     * @param io the IO library used for printing messages
     * @return true if the house is empty and validation fails, false otherwise
     */
    public boolean validateHouseNotEmpty(final int houseIndex, final IO io) {
        if (board[houseIndex].isEmpty()) {
            io.println("House is empty. Move again.");
            print(io);
            return true;
        }
        return false;
    }

    /**
     * Retrieves the index of the store corresponding to the given player ID.
     *
     * @param playerID the ID of the player, where 1 corresponds to Player 1 and 2 corresponds to Player 2
     * @return the index of the store associated with the specified player
     */
    public int getStoreIndex(final int playerID) {
        return (playerID == 1) ? player1Side.getEndIndex() : player2Side.getEndIndex();
    }

    /**
     * Executes a move for the player by redistributing seeds from the specified house
     * according to game rules. Handles logic such as capturing seeds, skipping opponent's store,
     * and granting an extra turn when applicable.
     *
     * @param playerID the ID of the player making the move; 1 represents Player 1, and 2 represents Player 2
     * @param houseIndex the index of the house from which seeds are taken for the move
     * @return true if the turn ends after the move, false if an extra turn is granted to the player
     */
    public boolean makeMove(final int playerID, int houseIndex) {
        int seeds = board[houseIndex].removeAllSeeds(); // Take seeds from house
        int oppositeHouseIndex;
        Side currentSide = (playerID == 1) ? player1Side : player2Side;
        Side opponentSide = (playerID == 1) ? player2Side : player1Side;
        
        while (seeds > 0) {
            // Move to the next pit, wrap around if needed
            houseIndex = (houseIndex + 1) % board.length;

            // Skip opponent's store
            if (houseIndex == opponentSide.getEndIndex()) {
                continue;
            }

            board[houseIndex].addSeeds(1);
            seeds--;
        }

        // Check if last seed landed in player's store (extra turn)
        if (houseIndex == currentSide.getEndIndex()) {
            return false;
        }

        // Capture logic
        if (!board[houseIndex].isStore() && (board[houseIndex].getSeeds() == 1)) {
            oppositeHouseIndex = (2 * NUM_HOUSES) - houseIndex;

            // Only capture if it's the player's side and opposite house has seeds
            if (isOnPlayerSide(houseIndex, playerID) && !board[oppositeHouseIndex].isEmpty()) {
                // Add captured seeds and the capturing seed to player's store
                currentSide.getStore().addSeeds(board[houseIndex].removeAllSeeds() +
                        board[oppositeHouseIndex].removeAllSeeds());
            }
        }

        return true; // Turn ends
    }

    /**
     * Checks if a given pit index is on the specified player's side of the board.
     *
     * @param pitIndex the index of the pit to check
     * @param playerID the ID of the player (1 or 2)
     * @return true if the pit is on the player's side, false otherwise
     */
    private boolean isOnPlayerSide(final int pitIndex, final int playerID) {
        Side side = (playerID == 1) ? player1Side : player2Side;
        return pitIndex >= side.getStartIndex() && pitIndex < side.getEndIndex();
    }

    /**
     * Checks if all the houses on the specified player's side of the board are empty.
     *
     * @param playerID the ID of the player whose side is being checked
     * @return true if all houses on the specified player's side are empty, false otherwise
     */
    public boolean isPlayerSideEmpty(final int playerID) {
        Side side = (playerID == 1) ? player1Side : player2Side;
        return side.areAllHousesEmpty();
    }

    /**
     * Calculates the total score of a specified player.
     *
     * @param playerID the ID of the player whose score is being calculated
     * @return the total score of the specified player
     */
    public int getPlayerScore(final int playerID) {
        Side side = (playerID == 1) ? player1Side : player2Side;
        return side.getScore();
    }

    /**
     * Gets the side of the board belonging to player 1.
     *
     * @return the PlayerSide for player 1
     */
    public PlayerSide getPlayer1Side() {
        return player1Side;
    }

    /**
     * Gets the side of the board belonging to player 2.
     *
     * @return the PlayerSide for player 2
     */
    public PlayerSide getPlayer2Side() {
        return player2Side;
    }
}
