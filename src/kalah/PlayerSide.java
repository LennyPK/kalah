package kalah;

/**
 * Interface representing a player's interaction with their side of the board.
 * This provides a clean abstraction for player operations without exposing
 * the internal board representation.
 */
public interface PlayerSide {
    /**
     * Gets the ID of the player who owns this side.
     *
     * @return the player ID (1 or 2)
     */
    int getPlayerID();

    /**
     * Validates and converts a player's move input to the corresponding house index.
     * The input should be between 1 and the number of houses.
     *
     * @param move the player's move input (1-based house number)
     * @return the corresponding house index, or -1 if the move is invalid
     */
    int validateAndConvertMove(int move);

    /**
     * Checks if a house at the given index is empty.
     *
     * @param houseIndex the index of the house to check
     * @return true if the house is empty, false otherwise
     */
    boolean isHouseEmpty(int houseIndex);

    /**
     * Gets the number of houses on this side.
     *
     * @return the number of houses
     */
    int getNumHouses();
} 