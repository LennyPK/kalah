package kalah;

import com.qualitascorpus.testsupport.IO;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the state of the game. Manages the game board, players, current player's turn, and game logic.
 */
public class GameState {
    private final Board         board;
    private final Player        player1;
    private final Player        player2;
    private Player              currentPlayer;
    private final List<Move>    moveHistory;

    /**
     * Constructs a new GameState object.
     * Initializes the game board and two players, and sets the first player as the current player.
     */
    public GameState() {
        this.board = new Board();
        this.player1 = new Player(board.getPlayer1Side(), board);
        this.player2 = new Player(board.getPlayer2Side(), board);
        this.currentPlayer = player1;
        this.moveHistory = new ArrayList<Move>();
    }

    /**
     * Retrieves the current game board.
     *
     * @return the Board object representing the current state of the game board
     */
    public Board getBoard() {
        return board;
    }

    /**
     * Retrieves the current player whose turn it is in the game.
     *
     * @return the Player object representing the current player
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Executes a game move for the current player based on their input.
     * Determines if the move is valid and switches the turn to the other player if necessary.
     * If the player quits (indicated by -1), the game stops processing moves.
     *
     * @param io the IO library used for user input
     * @return {@code false} if the player quits the game, {@code true} otherwise
     */
    public boolean makeMove(final IO io) {
        // Prompt the user for their move and retrieve user's response
        final int houseIndex = currentPlayer.getMove(io);
        
        // Player chooses to quit
        if (houseIndex == -1) {
            return false;
        }

        // Make move and check if player gets another turn
        final boolean shouldSwitchPlayer = board.makeMove(currentPlayer.getID(), houseIndex);
        
        // Record the move
        final Move move = new Move(currentPlayer.getID(), houseIndex, !shouldSwitchPlayer);
        moveHistory.add(move);
        
        // Switch player if needed
        if (shouldSwitchPlayer) {
            switchPlayer();
        }

        return true; // Progress with game
    }

    /**
     * Retrieves the history of all moves made during the game.
     *
     * @return a list of Move objects representing the sequence of moves made in the game
     */
    public List<Move> getMoveHistory() {
        return new ArrayList<Move>(moveHistory);
    }

    /**
     * Switches the current player to the other player.
     * If the current player is player1, it changes to player2, and vice versa.
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    /**
     * Determines if the game is over by checking if the current player's side of the board is empty.
     *
     * @return {@code true} if the current player's side is empty, indicating the game is over,
     *         {@code false} otherwise
     */
    public boolean isGameOver() {
        // Game is over if current player's side is empty
        return board.isPlayerSideEmpty(currentPlayer.getID());
    }

    /**
     * Displays the final scores of two players and determines the result of the game
     * (e.g., Player 1 wins, Player 2 wins, or a tie).
     *
     * @param io the IO library used for printing messages
     */
    public void displayScore(final IO io) {
        // Retrieve total scores from the board class
        final int p1Score = board.getPlayerScore(1);
        final int p2Score = board.getPlayerScore(2);

        // Display individual scores
        io.println("\tplayer 1:" + p1Score);
        io.println("\tplayer 2:" + p2Score);

        // Announce result
        if (p1Score > p2Score) {
            io.println("Player 1 wins!");
        } else if (p2Score > p1Score) {
            io.println("Player 2 wins!");
        } else {
            io.println("A tie!");
        }
    }
}
