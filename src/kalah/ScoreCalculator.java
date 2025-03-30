package kalah;

/**
 * Handles score calculation for the Kalah game.
 */
public class ScoreCalculator {
    private final Board board;

    /**
     * Creates a new ScoreCalculator.
     * @param board the game board to calculate scores for
     */
    public ScoreCalculator(Board board) {
        this.board = board;
    }

    /**
     * Calculates the total score of a specified player by summing the seeds
     * in their houses and store on the board.
     *
     * @param playerID the ID of the player whose score is being calculated
     * @return the total score of the specified player
     */
    public int calculatePlayerScore(final int playerID) {
        int score = 0;
        int start = (playerID == 1) ? 0 : (board.getNumHouses() + 1);
        int end = (playerID == 1) ? (board.getNumHouses() + 1) : board.getBoardSize();

        for (int i = start; i < end; i++) {
            score += board.getPitSeeds(i);
        }
        return score;
    }

    /**
     * Checks if all the houses on the specified player's side of the board are empty.
     *
     * @param playerID the ID of the player whose side is being checked
     * @return true if all houses on the specified player's side are empty
     */
    public boolean isPlayerSideEmpty(final int playerID) {
        int start = (playerID == 1) ? 0 : (board.getNumHouses() + 1);
        int end = (playerID == 1) ? board.getNumHouses() : (2 * board.getNumHouses() + 1);

        for (int i = start; i < end; i++) {
            if ((i != board.getP1StoreIndex()) && (i != board.getP2StoreIndex()) && !board.isHouseEmpty(i)) {
                return false;
            }
        }
        return true;
    }
} 