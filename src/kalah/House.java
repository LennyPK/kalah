package kalah;

/**
 * Represents a house on the Kalah board.
 * A house is a pit that can contain seeds and is used for capturing.
 * Houses are the main playable pits in the game.
 */
public class House extends Pit {
    /**
     * Creates a new house with the specified number of seeds.
     *
     * @param initialSeeds the initial number of seeds in the house
     */
    public House(final int initialSeeds) {
        super(initialSeeds);
    }

    /**
     * Determines if this pit is a store.
     * Houses are not stores, so this always returns false.
     *
     * @return false, as this is a house
     */
    @Override
    public boolean isStore() {
        return false;
    }
} 