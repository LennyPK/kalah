package kalah;

import com.qualitascorpus.testsupport.IO;
import com.qualitascorpus.testsupport.MockIO;

/**
 * This class is the starting point for a Kalah implementation using
 * the test infrastructure.
 * It is the main entry point for all game logic located in the GameState class.
 *
 * Starting board
 * +----+-------+-------+-------+-------+-------+-------+----+
 * | P2 | 6[ 4] | 5[ 4] | 4[ 4] | 3[ 4] | 2[ 4] | 1[ 4] |  0 |
 * |    |-------+-------+-------+-------+-------+-------|    |
 * |  0 | 1[ 4] | 2[ 4] | 3[ 4] | 4[ 4] | 5[ 4] | 6[ 4] | P1 |
 * +----+-------+-------+-------+-------+-------+-------+----+
 * P1: houses 0:5, store 6
 * P2: houses 7:12, store 13
 */
public class Kalah {
    final private boolean   BETTER_ENDING = false; // Change to true if you want to see a better ending :)
    private GameState       gameState;

    /**
     * The main entry point for the Kalah game application. This method initializes
     * the game and starts the gameplay process until the game is over.
     *
     * @param args command-line arguments passed to the program
     */
    public static void main(String[] args) {
        new Kalah().play(new MockIO());
    }

    /**
     * Starts the game loop for the Kalah game, managing the game state, player interactions,
     * and determining when the game ends. This method interacts with the IO library
     * to display the game board, receive player moves, and
     * display the final results after the game is over.
     *
     * @param io the given IO library used to display messages and handle input
     */
    public void play(final IO io) {
        // Initialize game
        gameState = new GameState();
        boolean gameInProgress = true;

        while (gameInProgress) {
            // Display current board state
            gameState.getBoard().print(io);

            // Check if game is over
            if (gameState.isGameOver()) {
                break;
            }

            // Get and process move from current player
            gameInProgress = gameState.makeMove(io);
        }

        // Game over, print final result
        if (BETTER_ENDING) {
            if (gameInProgress) printGameEnd(io); else printGameAbandoned(io) ;
        } else {
            printGameOver(io);
        }
        gameState.getBoard().print(io);

        // Display score only if game wasn't quit
        if (gameInProgress) {
            gameState.displayScore(io);
        }
    }

    private void printGameOver(IO io) {
        io.println("Game over");
    }

    /**
     * Alternate Game Over message
     *
     * @param io the given IO library used to display messages and handle input
     */
    private void printGameEnd(IO io) {
        io.println("-----------------------------------------------------------");
        io.println("                         GAME OVER                         ");
        io.println("-----------------------------------------------------------");
    }

    /**
     * Alternate Game Quit message
     *
     * @param io the given IO library used to display messages and handle input
     */
    private void printGameAbandoned(IO io) {
        io.println("-----------------------------------------------------------");
        io.println("                      GAME  ABANDONED                      ");
        io.println("-----------------------------------------------------------");
    }
}