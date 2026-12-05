package src.monopoly;

public class Driver {
    static void main(String[] args) {
        Board board = new Board();
        Player player = new Player();


        board.trackPlayerLanding(player.rollDice());

    }
}
