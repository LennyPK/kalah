package kalah;

import com.qualitascorpus.testsupport.IO;

/**
 * Handles validation of houses in the Kalah game.
 */
public class HouseValidator {
    private final Board board;

    /**
     * Creates a new HouseValidator.
     * @param board the game board to validate houses for
     */
    public HouseValidator(Board board) {
        this.board = board;
    }

    /**
     * Validates that the specified house is not empty.
     * @param houseIndex the index of the house to validate
     * @param io the given IO library used to display messages and handle input
     * @return {@code true} if the house is empty and validation fails, {@code false} otherwise
     */
    public boolean validateHouseNotEmpty(final int houseIndex, final IO io) {
        if (board.isHouseEmpty(houseIndex)) {
            io.println("House is empty. Move again.");
            board.print(io);
            return true;
        }
        return false;
    }

    /**
     * Checks if a house is empty.
     * @param houseIndex the index of the house to check
     * @return true if the house is empty
     */
    public boolean isHouseEmpty(final int houseIndex) {
        return board.getPitSeeds(houseIndex) == 0;
    }

    /**
     * Gets the index of the house opposite to the given house index.
     * @param houseIndex the index of the house to find the opposite of
     * @return the index of the opposite house
     */
    public int getOppositeHouseIndex(int houseIndex) {
        return (2 * board.getNumHouses()) - houseIndex;
    }
} 