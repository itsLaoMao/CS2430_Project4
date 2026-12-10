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
        player.setPlayerPosition(board.checkBound(player.getPlayerPosition() + player.rollDice()));
        board.trackPlayerLanding(player.getPlayerPosition());
    }

    private void resolveSpace() {
        //TODO
    }

    private void resolveChance() {
        //TODO
    }

    private void resolveCommunityChest() {
        //TODO
    }

    private void goToJail() {
        //TODO
    }

    private void jailTurn() {
        //TODO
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
        System.out.println("Total Landings: " + board.getTotalMovesMade());
        System.out.println();
    }
}

