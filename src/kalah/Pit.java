package kalah;

/**
 * Represents a house or store on the Kalah board belonging to a player.
 * Each pit contains a number of seeds.
 */
public class Pit {
    private int             seeds;
    private final boolean   isStore;
    private final int       playerID; // Owner of this pit (0 for no owner)

    /**
     * Creates a new pit with the specified number of seeds.
     *
     * @param initialSeeds the initial number of seeds in the house
     * @param isStore whether this house is a store
     * @param playerID the ID of the player who owns this house (1 or 2, or 0 for no owner)
     */
    public Pit(final int initialSeeds, final boolean isStore, final int playerID) {
        this.seeds = initialSeeds;
        this.isStore = isStore;
        this.playerID = playerID;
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
     * @return {@code true} if the pit is empty, {@code false} otherwise
     */
    public boolean isEmpty() {
        return seeds == 0;
    }

    /**
     * Checks if this pit is a store.
     *
     * @return {@code true} if this pit is a store, {@code false} otherwise
     */
    public boolean isStore() {
        return isStore;
    }

    /**
     * Gets the ID of the player who owns this pit.
     *
     * @return the player ID (1 or 2, or 0 for no owner)
     */
    public int getPlayerID() {
        return playerID;
    }
} 