package kalah;

/**
 * Manages store operations in the Kalah game.
 */
public class StoreManager {
    private final Board board;

    /**
     * Creates a new StoreManager.
     * @param board the game board to manage stores for
     */
    public StoreManager(Board board) {
        this.board = board;
    }

    /**
     * Gets the store index for a player.
     * @param playerID the ID of the player
     * @return the index of the player's store
     */
    public int getStoreIndex(final int playerID) {
        return (playerID == 1) ? board.getP1StoreIndex() : board.getP2StoreIndex();
    }

    /**
     * Checks if a pit is valid for a player (not the opponent's store).
     * @param pitIndex the index of the pit
     * @param playerID the player ID
     * @return true if the pit is valid for the player
     */
    public boolean isValidPitForPlayer(int pitIndex, int playerID) {
        return !((playerID == 1 && pitIndex == board.getP2StoreIndex()) || 
                (playerID == 2 && pitIndex == board.getP1StoreIndex()));
    }

    /**
     * Checks if a pit is the player's store.
     * @param pitIndex the index of the pit
     * @param playerID the player ID
     * @return true if the pit is the player's store
     */
    public boolean isPlayerStore(int pitIndex, int playerID) {
        return (playerID == 1 && pitIndex == board.getP1StoreIndex()) || 
               (playerID == 2 && pitIndex == board.getP2StoreIndex());
    }

    /**
     * Checks if a pit is a store.
     * @param pitIndex the index of the pit
     * @return true if the pit is a store
     */
    public boolean isStore(int pitIndex) {
        return pitIndex == board.getP1StoreIndex() || pitIndex == board.getP2StoreIndex();
    }
} 