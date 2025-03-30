package kalah;

import com.qualitascorpus.testsupport.IO;

/**
 * Represents a player in the game, responsible for taking turns and interacting
 * with the game board. A player has a unique ID, and performs game moves
 * by specifying a house index on the board.
 */
public class Player {
    // Constants used for user prompt
    private static final int    LOWER = 1;
    private static final int    UPPER = 6;
    private static final int    CANCEL_RESULT = -1;
    private static final String CANCEL_STR = "q";

    private final int   playerID;
    private final int   storeIndex;
    private final Board board;

    /**
     * Constructs a new Player object with the specified player ID and game board.
     * Store index is extracted from the board
     *
     * @param playerID the unique identifier for the player
     * @param board the game board associated with the player
     */
    public Player(final int playerID, final Board board) {
        this.playerID = playerID;
        this.board = board;
        this.storeIndex = board.getStoreIndex(playerID);
    }

    /**
     * Retrieves the unique identifier for the player.
     *
     * @return the player's unique ID as an integer (1 for player 1; 2 for player 2)
     */
    public int getID() {
        return playerID;
    }

    /**
     * Handles the player's move by prompting for input, validating the input,
     * and returning the corresponding board index for the move. The method
     * also allows the player to quit the game by entering a specific cancel value.
     *
     * @param io the IO object used to handle input and output operations
     * @return the board index of the valid move if the player's input is valid,
     *         or a cancel result value if the player chooses to quit
     */
    public int getMove(final IO io) {
        int move;       // Player's chosen move
        int houseIndex; // Index for player's chosen house in board array

        while (true) {
            // Prompt user for move input
            move = io.readInteger(
                    "Player P" + playerID + "'s turn - Specify house number or 'q' to quit: ",
                    LOWER,
                    UPPER,
                    CANCEL_RESULT,
                    CANCEL_STR
            );

            // Quit game
            if (move == CANCEL_RESULT) {
                return CANCEL_RESULT;
            }

            // Convert player input to board index
            houseIndex = (playerID == 1) ? move - 1 : move + UPPER;
            
            // Check if house is empty using board's validation,
            // Re-prompt user if invalid input (e.g. house has no seeds)
            if (!board.validateHouseNotEmpty(houseIndex, io)) {
                return houseIndex;
            }
        }
    }
}
