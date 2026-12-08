package src.monopoly;

public class Driver {
    static void main(String[] args) {
        Board board = new Board();
        Player player = new Player();

        board.trackPlayerLanding(player.rollDice());

        switch (board.getPlayerPosTile()) {
            case GO_TO_JAIL:
                //move player to jail tile and set inJail to true
                break;
            case CHANCE:
                break;
            case COMMUNITY_CHEST:
                break;

        }

    }
}
