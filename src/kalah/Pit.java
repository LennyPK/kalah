package kalah;

/**
 * Abstract base class representing a pit on the Kalah board.
 * A pit can be either a house or a store, each with their own specific behavior.
 * This class provides common functionality for seed management.
 */
public abstract class Pit {
    /** The number of seeds currently in the pit */
    protected int seeds;

    /**
     * Creates a new pit with the specified number of seeds.
     *
     * @param initialSeeds the initial number of seeds in the pit
     */
    protected Pit(final int initialSeeds) {
        this.seeds = initialSeeds;
    }

    /**
     * Gets the number of seeds in this pit.
     *
     * @return the number of seeds
     */
    public int getSeeds() {
        return seeds;
    }

    /**
     * Adds seeds to this pit.
     *
     * @param count the number of seeds to add
     */
    public void addSeeds(final int count) {
        this.seeds += count;
    }

    /**
     * Removes all seeds from this pit.
     *
     * @return the number of seeds removed
     */
    public int removeAllSeeds() {
        final int removedSeeds = seeds;
        seeds = 0;
        return removedSeeds;
    }

    /**
     * Checks if this pit is empty.
     *
     * @return true if the pit is empty, false otherwise
     */
    public boolean isEmpty() {
        return seeds == 0;
    }

    /**
     * Determines if this pit is a store.
     * This is an abstract method that must be implemented by subclasses.
     *
     * @return true if this pit is a store, false otherwise
     */
    public abstract boolean isStore();
} 