package kalah;

/**
 * Represents a store on the Kalah board.
 * A store is a pit that can contain seeds and is used for scoring.
 * Stores are the scoring pits at the ends of the board.
 */
public class Store extends Pit {
    /**
     * Creates a new store with the specified number of seeds.
     *
     * @param initialSeeds the initial number of seeds in the store
     */
    public Store(final int initialSeeds) {
        super(initialSeeds);
    }

    /**
     * Determines if this pit is a store.
     * Stores are stores, so this always returns true.
     *
     * @return true, as this is a store
     */
    @Override
    public boolean isStore() {
        return true;
    }
} 