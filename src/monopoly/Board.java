package src.monopoly;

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
    public static final int GO_SPACE_INDEX = 0;
    public static final int JAIL_SPACE_INDEX = 10;
    public static final int GO_TO_JAIL_SPACE_INDEX = 30;

    private int playerPosition = 0;

    public Board() {
        initializeBoard();
    }

    /**
     * Creation of the board after initialization of every space with its
     * spaces name, type and its landingCount
     */
    private void initializeBoard() {
        tiles[0] = new Tile("Go", 0, TileType.GO);
        tiles[1] = new Tile("Mediterranean Avenue", 0, TileType.PROPERTY);
        tiles[2] = new Tile("Community Chest", 0, TileType.COMMUNITY_CHEST);
        tiles[3] = new Tile("Baltic Avenue", 0, TileType.PROPERTY);
        tiles[4] = new Tile("Income Tax", 0, TileType.TAX);
        tiles[5] = new Tile("Reading Railroad", 0, TileType.RAILROAD);
        tiles[6] = new Tile("Oriental Avenue", 0, TileType.PROPERTY);
        tiles[7] = new Tile("Chance", 0, TileType.CHANCE);
        tiles[8] = new Tile("Vermont Avenue", 0, TileType.PROPERTY);
        tiles[9] = new Tile("Connecticut Avenue", 0, TileType.PROPERTY);
        tiles[10] = new Tile("Jail", 0, TileType.JAIL);
        tiles[11] = new Tile("St. Charles Place", 0, TileType.PROPERTY);
        tiles[12] = new Tile("Electric Company", 0, TileType.UTILITY);
        tiles[13] = new Tile("States Avenue", 0, TileType.PROPERTY);
        tiles[14] = new Tile("Virginia Avenue", 0, TileType.PROPERTY);
        tiles[15] = new Tile("Pennsylvania Railroad", 0, TileType.RAILROAD);
        tiles[16] = new Tile("St. James Place", 0, TileType.PROPERTY);
        tiles[17] = new Tile("Community Chest", 0, TileType.COMMUNITY_CHEST);
        tiles[18] = new Tile("Tennessee Avenue", 0, TileType.PROPERTY);
        tiles[19] = new Tile("New York Avenue", 0, TileType.PROPERTY);
        tiles[20] = new Tile("Free Parking", 0, TileType.FREE_PARKING);
        tiles[21] = new Tile("Kentucky Avenue", 0, TileType.PROPERTY);
        tiles[22] = new Tile("Chance", 0, TileType.CHANCE);
        tiles[23] = new Tile("Indiana Avenue", 0, TileType.PROPERTY);
        tiles[24] = new Tile("Illinois Avenue", 0, TileType.PROPERTY);
        tiles[25] = new Tile("B. & O. Railroad", 0, TileType.RAILROAD);
        tiles[26] = new Tile("Atlantic Avenue", 0, TileType.PROPERTY);
        tiles[27] = new Tile("Ventnor Avenue", 0, TileType.PROPERTY);
        tiles[28] = new Tile("Water Works", 0, TileType.UTILITY);
        tiles[29] = new Tile("Marvin Gardens", 0, TileType.PROPERTY);
        tiles[30] = new Tile("Go To Jail", 0, TileType.GO_TO_JAIL);
        tiles[31] = new Tile("Pacific Avenue", 0, TileType.PROPERTY);
        tiles[32] = new Tile("North Carolina Avenue", 0, TileType.PROPERTY);
        tiles[33] = new Tile("Community Chest", 0, TileType.COMMUNITY_CHEST);
        tiles[34] = new Tile("Pennsylvania Avenue", 0, TileType.PROPERTY);
        tiles[35] = new Tile("Short Line", 0, TileType.RAILROAD);
        tiles[36] = new Tile("Chance", 0, TileType.CHANCE);
        tiles[37] = new Tile("Park Place", 0, TileType.PROPERTY);
        tiles[38] = new Tile("Luxury Tax", 0, TileType.TAX);
        tiles[39] = new Tile("Boardwalk", 0, TileType.PROPERTY);
    }

    public int getPlayerPosition() {
        return playerPosition;
    }

    public TileType getPlayerPosTile() {
        return tiles[playerPosition].getTileType();
    }

    /**
     * records the landing spot as a counter on the given tile
     * need to be emphasized that this does not count as a turn.
     * turns and landing on a tile multiple instances are independent of each other
     * @param index int
     */
    public void trackPlayerLanding(int index){
        int safeIndex = checkBound(index);
        playerPosition = safeIndex;
        tiles[safeIndex].increaseLandingCount();
    }

    //increments the turn counter by one, called once per takeTurn() in Player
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
}

