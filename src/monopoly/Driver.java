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
        Driver driverA = new  Driver(JailStrategy.A);
        Driver driverB = new  Driver(JailStrategy.B);

        driverA.run(10000);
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
        }while (player.getRolledDoubles() && !player.isInJail());
    }

    private void resolveSpace() {
        switch (board.getTileType(player.getPlayerPosition())) {
            case CHANCE:
                resolveChance();
                break;
            case COMMUNITY_CHEST:
                resolveCommunityChest();
                break;
            case GO_TO_JAIL:
                goToJail();
                break;
            default:
                break;
        }
    }

    private void resolveChance() {

    }

    private void resolveCommunityChest() {
        //TODO
    }

    private void goToJail() {
        player.setPlayerPosition(Board.JAIL_SPACE_INDEX);
        player.setInJail(true);
    }

    private void jailTurn() {
        player.resetDoublesCounter();
        player.rollDice();
        if(strategy == JailStrategy.A) {
            //do strategy a
        } else if (strategy == JailStrategy.B) {
            //do strategy b
        }
        board.trackPlayerLanding(player.getPlayerPosition());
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

