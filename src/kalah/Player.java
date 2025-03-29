package kalah;

import com.qualitascorpus.testsupport.IO;

/**
 * Represents a player in the game, responsible for taking turns and interacting
 * with the game board. A player has a unique ID, and performs game moves
 * by specifying a house number on their side of the board.
 */
public class Player {
    // Constants used for user prompt
    private static final int    CANCEL_RESULT = -1;
    private static final String CANCEL_STR = "q";

    private final PlayerSide side;
    private final Board board;

    /**
     * Constructs a new Player object with the specified player side and game board.
     *
     * @param side the player's side of the board
     * @param board the game board associated with the player
     */
    public Player(final PlayerSide side, final Board board) {
        this.side = side;
        this.board = board;
    }

    /**
     * Retrieves the unique identifier for the player.
     *
     * @return the player's unique ID as an integer (1 for player 1; 2 for player 2)
     */
    public int getID() {
        return side.getPlayerID();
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
                    "Player P" + side.getPlayerID() + "'s turn - Specify house number or 'q' to quit: ",
                    1,
                    side.getNumHouses(),
                    CANCEL_RESULT,
                    CANCEL_STR
            );

            // Quit game
            if (move == CANCEL_RESULT) {
                return CANCEL_RESULT;
            }

            // Validate and convert move to board index
            houseIndex = side.validateAndConvertMove(move);
            
            // Check if house is empty
            if (!side.isHouseEmpty(houseIndex)) {
                return houseIndex;
            }
            
            // House is empty, show message and continue loop
            io.println("House is empty. Move again.");
            board.print(io);
        }
    }
}
