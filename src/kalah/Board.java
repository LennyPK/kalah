package kalah;

import com.qualitascorpus.testsupport.IO;

/**
 * The Board class represents the game board for Kalah.
 * It manages the board state and provides methods for commands to modify the board.
 */
public class Board {
    private final int 				NUM_HOUSES = 6;    // Number of houses per player
    private final int 				INITIAL_SEEDS = 4; // Initial number of seeds in each house

    private final Pit[] 			board;
    private final int 				p1StoreIndex;
    private final int 				p2StoreIndex;
    private final BoardDisplay 		display;
    private final ScoreCalculator 	scoreCalculator;
    private final HouseValidator 	houseValidator;
    private final StoreManager 		storeManager;

    public Board() {
        board = new Pit[2 * NUM_HOUSES + 2]; // 2 sets of houses + 2 stores
        p1StoreIndex = NUM_HOUSES;
        p2StoreIndex = 2 * NUM_HOUSES + 1;

        // Initialize player 1 houses
        for (int i = 0; i < NUM_HOUSES; i++) {
            board[i] = new Pit(INITIAL_SEEDS, false, 1);
        }

        // Initialize player 1 store
        board[p1StoreIndex] = new Pit(0, true, 1);

        // Initialize player 2 houses
        for (int i = p1StoreIndex + 1; i < p2StoreIndex; i++) {
            board[i] = new Pit(INITIAL_SEEDS, false, 2);
        }

        // Initialize player 2 store
        board[p2StoreIndex] = new Pit(0, true, 2);

        this.display = new BoardDisplay(this);
        this.scoreCalculator = new ScoreCalculator(this);
        this.houseValidator = new HouseValidator(this);
        this.storeManager = new StoreManager(this);
    }

    /**
     * Prints the current state of the board.
     * @param io the given IO library used to display messages and handle input
     */
    public void print(final IO io) {
        display.print(io);
    }

    /**
     * Validates that the given house is not empty.
     * @param houseIndex the index of the house to validate
     * @param io the given IO library used to display messages and handle input
     * @return {@code true} if the house is empty, {@code false} otherwise
     */
    public boolean validateHouseNotEmpty(final int houseIndex, final IO io) {
        return houseValidator.validateHouseNotEmpty(houseIndex, io);
    }

	/**
	 * Remove seeds from a pit.
	 * @param pitIndex the index of the pit
	 * @param count the number of seeds to remove
	 */
	public void removeSeedsFromPit(int pitIndex, int count) {
		board[pitIndex].addSeeds(-count);
	}

    /**
     * Removes all seeds from a pit.
     * @param pitIndex the index of the pit
     * @return the number of seeds removed
     */
    public int removeSeedsFromPit(int pitIndex) {
        return board[pitIndex].removeAllSeeds();
    }

    /**
     * Adds seeds to a pit.
     * @param pitIndex the index of the pit
     * @param count the number of seeds to add
     */
    public void addSeedsToPit(int pitIndex, int count) {
        board[pitIndex].addSeeds(count);
    }

    /**
     * Checks if a pit is valid for a player (not the opponent's store).
     * @param pitIndex the index of the pit
     * @param playerID the player ID
     * @return true if the pit is valid for the player
     */
    public boolean isValidPitForPlayer(int pitIndex, int playerID) {
        return storeManager.isValidPitForPlayer(pitIndex, playerID);
    }

    /**
     * Checks if a pit is the player's store.
     * @param pitIndex the index of the pit
     * @param playerID the player ID
     * @return true if the pit is the player's store
     */
    public boolean isPlayerStore(int pitIndex, int playerID) {
        return storeManager.isPlayerStore(pitIndex, playerID);
    }

    /**
     * Gets the size of the board.
     * @return the total number of pits on the board array
     */
    public int getBoardSize() {
        return board.length;
    }

    /**
     * Checks whether the house at the given index is empty.
     * @param houseIndex the index of the house to be checked
     * @return {@code true} if the house is empty, {@code false} otherwise
     */
    public boolean isHouseEmpty(final int houseIndex) {
        return houseValidator.isHouseEmpty(houseIndex);
    }

    /**
     * Gets the store index for a player.
     * @param playerID the ID of the player
     * @return the index of the player's store
     */
    public int getStoreIndex(final int playerID) {
        return storeManager.getStoreIndex(playerID);
    }

    /**
     * Checks if a player's side is empty.
     * @param playerID the ID of the player
     * @return true if the player's side is empty
     */
    public boolean isPlayerSideEmpty(final int playerID) {
        return scoreCalculator.isPlayerSideEmpty(playerID);
    }

    /**
     * Gets the number of houses per player.
     * @return the number of houses per player
     */
    public int getNumHouses() {
        return NUM_HOUSES;
    }

    /**
     * Gets the player's score.
     * @param playerID the ID of the player
     * @return the player's score
     */
    public int getPlayerScore(final int playerID) {
        return scoreCalculator.calculatePlayerScore(playerID);
    }

    /**
     * Gets the number of seeds in a pit.
     * @param pitIndex the index of the pit
     * @return the number of seeds in the pit
     */
    public int getPitSeeds(int pitIndex) {
        return board[pitIndex].getSeeds();
    }

    /**
     * Gets the player ID that owns a pit.
     * @param pitIndex the index of the pit
     * @return the player ID that owns the pit
     */
    public int getPitPlayerID(int pitIndex) {
        return board[pitIndex].getPlayerID();
    }

    /**
     * Checks if a pit is a store.
     * @param pitIndex the index of the pit
     * @return true if the pit is a store
     */
    public boolean isStore(int pitIndex) {
        return storeManager.isStore(pitIndex);
    }

    /**
     * Gets the store index for player 1.
     * @return the index of player 1's store
     */
    public int getP1StoreIndex() {
        return p1StoreIndex;
    }

    /**
     * Gets the store index for player 2.
     * @return the index of player 2's store
     */
    public int getP2StoreIndex() {
        return p2StoreIndex;
    }

    /**
     * Gets the index of the house opposite to the given house index.
     * @param houseIndex the index of the house to find the opposite of
     * @return the index of the opposite house
     */
    public int getOppositeHouseIndex(int houseIndex) {
        return houseValidator.getOppositeHouseIndex(houseIndex);
    }
}
