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

        driverA.run(100);
        driverB.run(100);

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
        player.setDoublesCounter(0);
        player.setPlayerPosition(board.checkBound(player.getPlayerPosition() + player.rollDice()));
        board.trackPlayerLanding(player.getPlayerPosition());
    }

    private void goToJail() {
        //TODO
    }

    private void resolveSpace() {
        //TODO
    }

    private void results() {
        Tile[] tiles = board.getTiles();

        System.out.println("Results: Strategy " + strategy);
        for (Tile tile : tiles) {
            System.out.println(tile);
        }
        System.out.println();
    }
}

