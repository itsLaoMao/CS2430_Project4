package src.monopoly;

public class Driver {
    private static final Board board = new Board();
    private static final Player player = new Player();

    static void main(String[] args) {
        board.trackPlayerLanding(player.rollDice());
    }

    public void goToJail() {

    }
}
