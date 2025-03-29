package kalah;

/**
 * Represents a player's side of the Kalah board.
 * A side contains a set of houses and a store, and manages operations specific to that side.
 */
public class Side implements PlayerSide {
    private final int playerID;
    private final House[] houses;
    private final Store store;
    private final int startIndex;
    private final int endIndex;

    /**
     * Creates a new side for a player with the specified number of houses.
     *
     * @param playerID the ID of the player (1 or 2)
     * @param numHouses the number of houses on this side
     * @param initialSeeds the initial number of seeds in each house
     * @param startIndex the starting index of this side in the board array
     * @param endIndex the ending index of this side in the board array
     */
    public Side(final int playerID, final int numHouses, final int initialSeeds, 
                final int startIndex, final int endIndex) {
        this.playerID = playerID;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        
        // Initialize houses
        this.houses = new House[numHouses];
        for (int i = 0; i < numHouses; i++) {
            this.houses[i] = new House(initialSeeds);
        }
        
        // Initialize store
        this.store = new Store(0);
    }

    @Override
    public int getPlayerID() {
        return playerID;
    }

    /**
     * Gets the store on this side.
     *
     * @return the store
     */
    public Store getStore() {
        return store;
    }

    /**
     * Gets a house at the specified index.
     *
     * @param index the index of the house (0 to numHouses-1)
     * @return the house at the specified index
     */
    public House getHouse(final int index) {
        return houses[index];
    }

    /**
     * Gets the starting index of this side in the board array.
     *
     * @return the starting index
     */
    public int getStartIndex() {
        return startIndex;
    }

    /**
     * Gets the ending index of this side in the board array.
     *
     * @return the ending index
     */
    public int getEndIndex() {
        return endIndex;
    }

    @Override
    public int getNumHouses() {
        return houses.length;
    }

    @Override
    public boolean isHouseEmpty(int houseIndex) {
        // Convert board index to local house index
        int localIndex = houseIndex - startIndex;
        if (localIndex < 0 || localIndex >= houses.length) {
            return true; // Invalid index, treat as empty
        }
        return houses[localIndex].isEmpty();
    }

    @Override
    public int validateAndConvertMove(int move) {
        // Validate move is within range
        if (move < 1 || move > houses.length) {
            return -1;
        }
        
        // Convert 1-based move to board index
        return startIndex + (move - 1);
    }

    /**
     * Checks if all houses on this side are empty.
     *
     * @return true if all houses are empty, false otherwise
     */
    public boolean areAllHousesEmpty() {
        for (House house : houses) {
            if (!house.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Calculates the total score for this side.
     *
     * @return the total score (sum of seeds in houses and store)
     */
    public int getScore() {
        int score = store.getSeeds();
        for (House house : houses) {
            score += house.getSeeds();
        }
        return score;
    }
} 