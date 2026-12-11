package src.monopoly;

public class Driver {
    private final JailStrategy strategy;
    private final Board board;
    private final Player player;
    private final Deck<ChanceCard> chanceDeck;
    private final Deck<CommunityChestCard> communityChestDeck;

    public Driver(JailStrategy strategy) {
        this.strategy = strategy;
        board = new Board();
        player = new Player();
        chanceDeck = new Deck<>(ChanceCard.values());
        communityChestDeck = new Deck<>(CommunityChestCard.values());
    }

    public static void main(String[] args) {
        Driver driverA = new Driver(JailStrategy.A);
        Driver driverB = new Driver(JailStrategy.B);

        driverA.run(10);
        driverB.run(10000);

        driverA.results();
        driverB.results();
    }

    private void run(int turns) {
        for (int i = 0; i < turns; i++) {
            takeTurn();
        }
    }

    private void takeTurn() {
        board.trackPlayerTurn();
        player.resetDoublesCounter();
        if (player.isInJail()) {
            jailTurn();
        } else {
            normalTurn();
        }
    }

    private void normalTurn() {
        do {
            int diceRoll = player.rollDice();
            if (player.getDoublesCounter() == 3) {
                goToJail();
            } else {
                player.setPlayerPosition(board.checkBound(player.getPlayerPosition() + diceRoll));
                resolveSpace();
            }
            board.trackPlayerLanding(player.getPlayerPosition());
        } while (player.getRolledDoubles() && !player.isInJail());
    }

    private void resolveSpace() {
        switch (board.getTileType(player.getPlayerPosition())) {
            case CHANCE:
                if (resolveChance()) {
                    resolveSpace();
                }
                break;
            case COMMUNITY_CHEST:
                if (resolveCommunityChest()) {
                    resolveSpace();
                }
                break;
            case GO_TO_JAIL:
                goToJail();
                break;
            default:
                break;
        }
    }

    private boolean resolveChance() {
        ChanceCard drawnCard = chanceDeck.draw();
        if (drawnCard != ChanceCard.GET_OUT_OF_JAIL_FREE) {
            chanceDeck.discard(drawnCard);
        }
        return switch (drawnCard) {
            case GET_OUT_OF_JAIL_FREE -> {
                player.addGetOutOfJailFreeCardChance();
                yield false;
            }
            case ADVANCE_TO_BOARDWALK -> {
                player.setPlayerPosition(Board.BOARD_WALK_INDEX);
                yield true;
            }
            case ADVANCE_TO_GO -> {
                player.setPlayerPosition(Board.GO_INDEX);
                yield true;
            }
            case ADVANCE_TO_ILLINOIS_AVENUE -> {
                player.setPlayerPosition(Board.ILLINOIS_AVENUE_INDEX);
                yield true;
            }
            case ADVANCE_TO_ST_CHARLES_PLACE -> {
                player.setPlayerPosition(Board.ST_CHARLES_PLACE_INDEX);
                yield true;
            }
            case ADVANCE_TO_READING_RAILROAD -> {
                player.setPlayerPosition(Board.READING_RAILROAD_INDEX);
                yield true;
            }
            case ADVANCE_TO_NEAREST_RAILROAD_ONE, ADVANCE_TO_NEAREST_RAILROAD_TWO -> {
                player.setPlayerPosition(nearestTile(TileType.RAILROAD));
                yield true;
            }
            case ADVANCE_TO_NEAREST_UTILITY -> {
                player.setPlayerPosition(nearestTile(TileType.UTILITY));
                yield true;
            }
            case GO_BACK_THREE_SPACES -> {
                player.setPlayerPosition(board.checkBound(player.getPlayerPosition() - 3));
                yield true;
            }
            case GO_TO_JAIL -> {
                goToJail();
                yield false;
            }
            case BANK_DIVIDEND, GENERAL_REPAIRS,
                 SPEEDING_FINE, CHAIRMAN_OF_THE_BOARD,
                 BUILDING_LOAN_MATURES -> false;
        };
    }

    private boolean resolveCommunityChest() {
        CommunityChestCard drawnCard = communityChestDeck.draw();
        if (drawnCard != CommunityChestCard.GET_OUT_OF_JAIL_FREE) {
            communityChestDeck.discard(drawnCard);
        }
        return switch (drawnCard) {
            case ADVANCE_TO_GO -> {
                player.setPlayerPosition(Board.GO_INDEX);
                yield true;
            }
            case GET_OUT_OF_JAIL_FREE -> {
                player.addGetOutOfJailFreeCardCommC();
                yield false;
            }
            case GO_TO_JAIL -> {
                goToJail();
                yield false;
            }
            case BANK_ERROR, DOCTORS_FEE, SALE_OF_STOCK, HOLIDAY_FUND, INCOME_TAX_REFUND,
                 BIRTHDAY, LIFE_INSURANCE, HOSPITAL_FEES, SCHOOL_FEES, CONSULTANCY_FEE,
                 STREET_REPAIRS, BEAUTY_CONTEST, INHERITANCE -> false;
        };
    }

    private int nearestTile(TileType tileType) {
        int index = board.checkBound(player.getPlayerPosition() + 1);
        while (tileType != board.getTileType(index)) {
            index++;
            index = board.checkBound(index);
        }
        return index;
    }

    private void goToJail() {
        player.setPlayerPosition(Board.JAIL_INDEX);
        player.setInJail(true);
    }

    private void jailTurn() {
        int jailDiceRoll = player.rollDice();
        if (strategy == JailStrategy.A) {
            switch (player.exitJailStrategyA()) {
                case USED_CHANCE_CARD -> {
                    chanceDeck.discard(ChanceCard.GET_OUT_OF_JAIL_FREE);
                    player.setInJail(false);
                    player.resetDoublesCounter();
                    normalTurn();
                }
                case USED_COMMUNITY_CARD ->  {
                    communityChestDeck.discard(CommunityChestCard.GET_OUT_OF_JAIL_FREE);
                    player.setInJail(false);
                    player.resetDoublesCounter();
                    normalTurn();
                }
                case PAID_FINE -> {
                    player.setInJail(false);
                    player.resetDoublesCounter();
                    normalTurn();
                }
            }
        } else if (strategy == JailStrategy.B) {
            switch (player.exitJailStrategyB()) {
                case USED_CHANCE_CARD -> {
                    chanceDeck.discard(ChanceCard.GET_OUT_OF_JAIL_FREE);
                    player.setInJail(false);
                    player.resetDoublesCounter();
                    normalTurn();
                }
                case USED_COMMUNITY_CARD ->  {
                    communityChestDeck.discard(CommunityChestCard.GET_OUT_OF_JAIL_FREE);
                    player.setInJail(false);
                    player.resetDoublesCounter();
                    normalTurn();
                }
                case ROLLED_DOUBLES, FORCE_PAID_FINE -> {
                    player.setInJail(false);
                    player.setPlayerPosition(board.checkBound(player.getPlayerPosition() + jailDiceRoll));
                }
                case STAYED_IN_JAIL -> {
                    board.trackPlayerLanding(player.getPlayerPosition());
                }
            }
        }
    }

    private void results() {
        Tile[] tiles = board.getTiles();
        int tilesLanded = 0;

        System.out.println("Results: Strategy " + strategy);
        for (Tile tile : tiles) {
            System.out.println(tile);
            tilesLanded += tile.getLandingCount();
        }
        System.out.println("Player Turns: " + board.getTotalMovesMade());
        System.out.println("Total Landings: " + tilesLanded);
        System.out.println();
    }
}

