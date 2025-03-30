package kalah;

import com.qualitascorpus.testsupport.IO;

/**
 * The Board class represents the game board for Kalah.
 * It manages the board state, seed distribution, and board display.
 * The board consists of two sets of houses and two stores; one for each player.
 * Each house starts with an initial number of seeds.
 */
public class Board {
    private static final int NUM_HOUSES = 6;    // Number of houses per player
    private static final int INITIAL_SEEDS = 4; // Initial number of seeds in each house

    private final Pit[]     board;
    private final int       p1StoreIndex;
    private final int       p2StoreIndex;

    /**
     * Constructs a new Board object for a two-player game.
     * Each house is initialized with a predefined number of seeds, while the stores start with zero seeds.
     */
    public Board() {
        board = new Pit[2 * NUM_HOUSES + 2]; // 2 sets of houses + 2 stores
        p1StoreIndex = NUM_HOUSES;
        p2StoreIndex = 2 * NUM_HOUSES + 1;

        // Initialize player 1's houses
        for (int i = 0; i < NUM_HOUSES; i++) {
            board[i] = new Pit(INITIAL_SEEDS, false, 1);
        }

        // Initialize player 1's store
        board[p1StoreIndex] = new Pit(0, true, 1);

        // Initialize player 2's houses
        for (int i = p1StoreIndex + 1; i < p2StoreIndex; i++) {
            board[i] = new Pit(INITIAL_SEEDS, false, 2);
        }

        // Initialize player 2's store
        board[p2StoreIndex] = new Pit(0, true, 2);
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
        for (int i = p2StoreIndex - 1; i > p1StoreIndex; i--) {
            io.print(" " + (i - NUM_HOUSES) + "[" + formatPit(i) + "] |");
        }

        // Print P1's store seeds
        io.println(" " + formatPit(p1StoreIndex) + " |");
        io.println("|    |-------+-------+-------+-------+-------+-------|    |");

        // ---- BOTTOM ROW ----
        io.print("| " + formatPit(p2StoreIndex) + " |");

        // Print P1 houses
        for (int i = 0; i < p1StoreIndex; i++) {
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
        return (playerID == 1) ? p1StoreIndex : p2StoreIndex;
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
        int playerStoreIndex;
        
        while (seeds > 0) {
            // Move to the next pit, wrap around if needed
            houseIndex = (houseIndex + 1) % board.length;

            // Skip opponent's store
            if (((playerID == 1) && (houseIndex == p2StoreIndex)) || ((playerID == 2) && (houseIndex == p1StoreIndex))) {
                continue;
            }

            board[houseIndex].addSeeds(1);
            seeds--;
        }

        // Check if last seed landed in player's store (extra turn)
        if (((playerID == 1) && (houseIndex == p1StoreIndex)) || ((playerID == 2) && (houseIndex == p2StoreIndex))) {
            return false;
        }

        // Capture logic
        if (!board[houseIndex].isStore() && (board[houseIndex].getSeeds() == 1)) {
            oppositeHouseIndex = (2 * NUM_HOUSES) - houseIndex;

            // Only capture if it's the player's side and opposite house has seeds
            if ((board[houseIndex].getPlayerID() == playerID) && !board[oppositeHouseIndex].isEmpty()) {
                playerStoreIndex = (playerID == 1) ? p1StoreIndex : p2StoreIndex;

                // Add captured seeds and the capturing seed to player's store
                board[playerStoreIndex].addSeeds(board[houseIndex].removeAllSeeds() +
                        board[oppositeHouseIndex].removeAllSeeds());
            }
        }

        return true; // Turn ends
    }

    /**
     * Checks if all the houses on the specified player's side of the board are empty.
     * A player's side is empty if all houses on their side contain 0 seeds.
     *
     * @param playerID the ID of the player whose side is being checked; 1 represents Player 1, and 2 represents Player 2
     * @return true if all houses on the specified player's side are empty, false otherwise
     */
    public boolean isPlayerSideEmpty(final int playerID) {
        int start = (playerID == 1) ? 0 : (NUM_HOUSES + 1);             // Get starting index of player's pits
        int end = (playerID == 1) ? NUM_HOUSES : (2 * NUM_HOUSES + 1);  // Get last index of player's pits

        for (int i = start; i < end; i++) {
            if ((i != p1StoreIndex) && (i != p2StoreIndex) && !board[i].isEmpty()) {
                return false;
            }
        }
        return true; // Houses for the given player are empty
    }

    /**
     * Calculates the total score of a specified player by summing the seeds
     * in their houses and store on the board.
     *
     * @param playerID the ID of the player whose side is being checked; 1 represents Player 1, and 2 represents Player 2
     * @return the total score of the specified player
     */
    public int getPlayerScore(final int playerID) {
        int score = 0;
        int start = (playerID == 1) ? 0 : (NUM_HOUSES + 1);             // Get starting index of player's pits
        int end = (playerID == 1) ? (NUM_HOUSES + 1) : board.length;    // Get last index of player's pits

        for (int i = start; i < end; i++) {
            score += board[i].getSeeds();
        }
        return score;
    }
}
