package src.monopoly;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * This class acts as the board for the monopoly game, A standard 40 space board
 * Along with it this class will store the names/type of each square
 * Track the number of times the simulation will land on each square
 * Manages the additional mechanics of Chance and Community Chest decks as collection of shuffled cards,
 * including a discard pile that gets reshuffled into a new and usable deck when it empties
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

    //Chance and Community Chest decks that can be shuffled and reshuffled once their decks are empty
    private List<ChanceCard> chanceDeck = new ArrayList<ChanceCard>();
    private List<ChanceCard> chanceDiscard = new ArrayList<ChanceCard>();
    private List<CommunityChestCard> communityChestDeck = new ArrayList<CommunityChestCard>();
    private List<CommunityChestCard> communityChestDiscard = new ArrayList<CommunityChestCard>();

    public Board() {
        initializeBoard();
        initializeDeck(chanceDeck, ChanceCard.values());
        initializeDeck(communityChestDeck, CommunityChestCard.values());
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

    private <E extends Enum<E>> void initializeDeck(List<E> deck, E[] cards) {
        deck.addAll(Arrays.asList(cards));
        shuffleDeck(deck);
    }

    /**
     * Shuffles the deck that is passed to it. Takes any Enum based List as a parameter
     *
     * @param deck any Enum based List
     */
    private void shuffleDeck(List<? extends Enum<?>> deck) {
        Collections.shuffle(deck);
    }

    public int getPlayerPosition() {
        return playerPosition;
    }

    public TileType getPlayerPosTile() {
        return tiles[playerPosition].getTileType();
    }

    /**
     * A list of cards in the Chance Deck that strictly advance or move the player back spaces
     * ChanceCard
     */
    public enum ChanceCard {
        ADVANCE_TO_BOARDWALK,
        ADVANCE_TO_GO,
        ADVANCE_TO_ILLINOIS_AVENUE,
        ADVANCE_TO_ST_CHARLES_PLACE,
        ADVANCE_TO_NEAREST_RAILROAD_ONE,
        ADVANCE_TO_NEAREST_RAILROAD_TWO,
        ADVANCE_TO_NEAREST_UTILITY,
        BANK_DIVIDEND,
        GET_OUT_OF_JAIL_FREE,
        GO_BACK_THREE_SPACES,
        GO_TO_JAIL,
        GENERAL_REPAIRS,
        SPEEDING_FINE,
        ADVANCE_TO_READING_RAILROAD,
        CHAIRMAN_OF_THE_BOARD,
        BUILDING_LOAN_MATURES
    }

    public enum CommunityChestCard {
        ADVANCE_TO_GO,
        BANK_ERROR,
        DOCTORS_FEE,
        SALE_OF_STOCK,
        GET_OUT_OF_JAIL_FREE,
        GO_TO_JAIL,
        HOLIDAY_FUND,
        INCOME_TAX_REFUND,
        BIRTHDAY,
        LIFE_INSURANCE,
        HOSPITAL_FEES,
        SCHOOL_FEES,
        CONSULTANCY_FEE,
        STREET_REPAIRS,
        BEAUTY_CONTEST,
        INHERITANCE
    }

    // draw a card from chance
    public ChanceCard drawChance(){
        if(chanceDeck.isEmpty()){
            reshuffleChanceDeck();
        }
        return chanceDeck.remove(chanceDeck.size() - 1);
    }

    // discards the chance card after effect resolution
    public void discardChance(ChanceCard card){
        if(card != null){
            chanceDiscard.add(card);
        }
    }

    // draw a card from the community chest
    public CommunityChestCard drawCommunityChestCard(){
        if(communityChestDeck.isEmpty()){
            reshuffleCommunityChestDeck();
        }
        return communityChestDeck.removeLast();
    }

    // discards community chest card after effect resolution
    public void discardCommunityChest(CommunityChestCard card){
        if(card != null){
            communityChestDiscard.add(card);
        }
    }

    // methods that reshuffle chance and community chest decks once the discard pile is full
    private void reshuffleChanceDeck(){
        chanceDeck.addAll(chanceDiscard);
        chanceDiscard.clear();
        Collections.shuffle(chanceDeck);
    }

    private void reshuffleCommunityChestDeck(){
        communityChestDeck.addAll(communityChestDiscard);
        communityChestDiscard.clear();
        Collections.shuffle(communityChestDeck);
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

