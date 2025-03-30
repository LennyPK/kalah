package kalah;

/**
 * CaptureCommand represents a capture action in the Kalah game.
 * It handles capturing seeds from the opponent's house when the last seed lands in an empty house.
 */
public class CaptureCommand implements Command {
    private final Board board;
    private final int 	playerID;
    private final int 	lastPitIndex;
    private boolean 	capturePerformed;
    private int 		capturedSeeds;

    /**
     * Creates a new CaptureCommand.
     * @param board the game board
     * @param playerID the ID of the player making the capture
     * @param lastPitIndex the index of the pit where the last seed landed
     */
    public CaptureCommand(Board board, int playerID, int lastPitIndex) {
        this.board = board;
        this.playerID = playerID;
        this.lastPitIndex = lastPitIndex;
        this.capturePerformed = false;
    }

    @Override
    public boolean execute() {
        // Only capture if:
        // 1. Last pit is not a store
        // 2. Last pit has exactly 1 seed
        // 3. Last pit belongs to the current player
        // 4. Opposite house has seeds
        if (!board.isStore(lastPitIndex) && board.getPitSeeds(lastPitIndex) == 1 && board.getPitPlayerID(lastPitIndex) == playerID) {
            int oppositeHouseIndex = board.getOppositeHouseIndex(lastPitIndex);
            if (!board.isHouseEmpty(oppositeHouseIndex)) {
                // Capture
                int playerStoreIndex = (playerID == 1) ? board.getP1StoreIndex() : board.getP2StoreIndex();
                capturedSeeds = board.removeSeedsFromPit(lastPitIndex) + board.removeSeedsFromPit(oppositeHouseIndex);
                board.addSeedsToPit(playerStoreIndex, capturedSeeds);
                capturePerformed = true;
            }
        }
        return true; // Capture doesn't affect turn
    }

    @Override
    public void undo() {
        if (capturePerformed) {
            int oppositeHouseIndex = board.getOppositeHouseIndex(lastPitIndex);
            int playerStoreIndex = (playerID == 1) ? board.getP1StoreIndex() : board.getP2StoreIndex();
            
            // Restore captured seeds
            board.removeSeedsFromPit(playerStoreIndex, capturedSeeds);
            board.addSeedsToPit(lastPitIndex, 1); // Restore the capturing seed
            board.addSeedsToPit(oppositeHouseIndex, capturedSeeds - 1); // Restore captured seeds
        }
    }
} 