package kalah;

/**
 * Represents a move made by a player in the Kalah game.
 * A move consists of selecting a house and distributing its seeds.
 */
public class Move {
    private final int       playerID;
    private final int       houseIndex;
    private final boolean   extraTurn;

    /**
     * Creates a new move.
     *
     * @param playerID the ID of the player making the move
     * @param houseIndex the index of the house selected for the move
     * @param extraTurn whether this move resulted in an extra turn
     */
    public Move(final int playerID, final int houseIndex, final boolean extraTurn) {
        this.playerID = playerID;
        this.houseIndex = houseIndex;
        this.extraTurn = extraTurn;
    }

    /**
     * Gets the ID of the player who made this move.
     *
     * @return the player ID
     */
    public int getPlayerID() {
        return playerID;
    }

    /**
     * Gets the index of the house selected for this move.
     *
     * @return the house index
     */
    public int getHouseIndex() {
        return houseIndex;
    }
} 