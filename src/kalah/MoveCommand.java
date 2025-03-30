package kalah;

/**
 * MoveCommand represents a move action in the Kalah game.
 * It handles the distribution of seeds from a selected house.
 */
public class MoveCommand implements Command {
    private final Board board;
    private final int 	playerID;
    private final int 	houseIndex;
    private int 		lastPitIndex;
    private int 		seedsDistributed;

    /**
     * Creates a new MoveCommand.
     * @param board the game board
     * @param playerID the ID of the player making the move
     * @param houseIndex the index of the house to move from
     */
    public MoveCommand(Board board, int playerID, int houseIndex) {
        this.board = board;
        this.playerID = playerID;
        this.houseIndex = houseIndex;
    }

    @Override
    public boolean execute() {
        // Take seeds from the selected house
        seedsDistributed = board.removeSeedsFromPit(houseIndex);
        
        // Distribute seeds
        lastPitIndex = distributeSeeds(houseIndex, seedsDistributed);
        
        // Check if last seed landed in player's store (extra turn)
        return !board.isPlayerStore(lastPitIndex, playerID);
    }

    @Override
    public void undo() {
        // Restore seeds to the original house
        board.addSeedsToPit(houseIndex, seedsDistributed);
        
        // Remove distributed seeds from their final positions
        int currentIndex = (houseIndex + 1) % board.getBoardSize();
        int seedsToRemove = seedsDistributed;
        
        while (seedsToRemove > 0) {
            if (board.isValidPitForPlayer(currentIndex, playerID)) {
                board.removeSeedsFromPit(currentIndex, 1);
                seedsToRemove--;
            }
            currentIndex = (currentIndex + 1) % board.getBoardSize();
        }
    }

    /**
     * Distributes seeds around the board starting from the given house index.
     * @param startIndex the index to start distributing from
     * @param seeds the number of seeds to distribute
     * @return the index of the last pit that received a seed
     */
    private int distributeSeeds(int startIndex, int seeds) {
        int currentIndex = startIndex;
        int remainingSeeds = seeds;
        
        while (remainingSeeds > 0) {
            currentIndex = (currentIndex + 1) % board.getBoardSize();
            
            // Skip opponent's store
            if (!board.isValidPitForPlayer(currentIndex, playerID)) {
                continue;
            }
            
            board.addSeedsToPit(currentIndex, 1);
            remainingSeeds--;
        }
        
        return currentIndex;
    }

    /**
     * Gets the index of the last pit that received a seed during this move.
     * @return the last pit index
     */
    public int getLastPitIndex() {
        return lastPitIndex;
    }
} 