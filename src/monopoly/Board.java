package src.monopoly;

import java.util.Arrays;

/**
 * This class acts as the board for the monopoly game, A standard 40 space board
 * Along with it this class will store the names/type of each square
 * Track the number of times the simulation will land on each square
 * <p>
 * Board
 */
public class Board {
    private int totalMovesMade;
    private final Tile[] tiles = new Tile[BOARD_SIZE];
    public static final int BOARD_SIZE = 40;
    public static final int GO_INDEX = 0;
    public static final int READING_RAILROAD_INDEX = 5;
    public static final int JAIL_INDEX = 10;
    public static final int ST_CHARLES_PLACE_INDEX = 11;
    public static final int ILLINOIS_AVENUE_INDEX = 24;
    public static final int GO_TO_JAIL_INDEX = 30;
    public static final int BOARD_WALK_INDEX = 39;

    public Board() {
        initializeBoard();
    }

    /**
     * Creation of the board after initialization of every space with its
     * spaces name, type and its landingCount
     */
    private void initializeBoard() {
        tiles[0] = new Tile("Go", TileType.GO);
        tiles[1] = new Tile("Mediterranean Avenue", TileType.PROPERTY);
        tiles[2] = new Tile("Community Chest", TileType.COMMUNITY_CHEST);
        tiles[3] = new Tile("Baltic Avenue", TileType.PROPERTY);
        tiles[4] = new Tile("Income Tax", TileType.TAX);
        tiles[5] = new Tile("Reading Railroad", TileType.RAILROAD);
        tiles[6] = new Tile("Oriental Avenue", TileType.PROPERTY);
        tiles[7] = new Tile("Chance", TileType.CHANCE);
        tiles[8] = new Tile("Vermont Avenue", TileType.PROPERTY);
        tiles[9] = new Tile("Connecticut Avenue", TileType.PROPERTY);
        tiles[10] = new Tile("Jail", TileType.JAIL);
        tiles[11] = new Tile("St. Charles Place", TileType.PROPERTY);
        tiles[12] = new Tile("Electric Company", TileType.UTILITY);
        tiles[13] = new Tile("States Avenue", TileType.PROPERTY);
        tiles[14] = new Tile("Virginia Avenue", TileType.PROPERTY);
        tiles[15] = new Tile("Pennsylvania Railroad", TileType.RAILROAD);
        tiles[16] = new Tile("St. James Place", TileType.PROPERTY);
        tiles[17] = new Tile("Community Chest", TileType.COMMUNITY_CHEST);
        tiles[18] = new Tile("Tennessee Avenue", TileType.PROPERTY);
        tiles[19] = new Tile("New York Avenue", TileType.PROPERTY);
        tiles[20] = new Tile("Free Parking", TileType.FREE_PARKING);
        tiles[21] = new Tile("Kentucky Avenue", TileType.PROPERTY);
        tiles[22] = new Tile("Chance", TileType.CHANCE);
        tiles[23] = new Tile("Indiana Avenue",TileType.PROPERTY);
        tiles[24] = new Tile("Illinois Avenue", TileType.PROPERTY);
        tiles[25] = new Tile("B. & O. Railroad", TileType.RAILROAD);
        tiles[26] = new Tile("Atlantic Avenue", TileType.PROPERTY);
        tiles[27] = new Tile("Ventnor Avenue", TileType.PROPERTY);
        tiles[28] = new Tile("Water Works", TileType.UTILITY);
        tiles[29] = new Tile("Marvin Gardens", TileType.PROPERTY);
        tiles[30] = new Tile("Go To Jail", TileType.GO_TO_JAIL);
        tiles[31] = new Tile("Pacific Avenue", TileType.PROPERTY);
        tiles[32] = new Tile("North Carolina Avenue", TileType.PROPERTY);
        tiles[33] = new Tile("Community Chest", TileType.COMMUNITY_CHEST);
        tiles[34] = new Tile("Pennsylvania Avenue", TileType.PROPERTY);
        tiles[35] = new Tile("Short Line", TileType.RAILROAD);
        tiles[36] = new Tile("Chance", TileType.CHANCE);
        tiles[37] = new Tile("Park Place", TileType.PROPERTY);
        tiles[38] = new Tile("Luxury Tax", TileType.TAX);
        tiles[39] = new Tile("Boardwalk", TileType.PROPERTY);
    }

    public TileType getTileType(int tileIndex) {
        return tiles[tileIndex].getTileType();
    }

    public Tile[] getTiles() {
        return Arrays.copyOf(tiles, tiles.length);
    }

    /**
     * records the landing spot as a counter on the given tile
     * need to be emphasized that this does not count as a turn.
     * turns and landing on a tile multiple instances are independent of each other
     * @param index int
     */
    public void trackPlayerLanding(int index){
        int safeIndex = checkBound(index);
        tiles[safeIndex].increaseLandingCount();
    }

    //increments the turn counter by one, called once per takeTurn() in Driver
    public void trackPlayerTurn(){
        totalMovesMade++;
    }

    /**
     * safety check method to ensure that no movements go out of bounds
     * @param index int
     * @return validIndex: a valid tile in the 40 index board.
     */
    public int checkBound(int index){
        int validIndex = index % BOARD_SIZE;

        if(validIndex < 0){
            validIndex += BOARD_SIZE;
        }
        return validIndex;
    }

    public int getTotalMovesMade() {
        return totalMovesMade;
    }
}

