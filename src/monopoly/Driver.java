package src.monopoly;

public class Driver {

    public static void main(String[] args) {
        Board board = new Board();
        Player player = new Player();
        Deck<ChanceCard> chanceDeck = new Deck<>(ChanceCard.values());
        Deck<CommunityChestCard> communityChestDeck = new Deck<>(CommunityChestCard.values());

        /**
         * Runs once per turn
         * check if player is in jail
         *
         * runs only if the player is in jail
         * the exit strategy
         *
         * what has to run again when a card moves the player
         * the discard card
         */
    }
}
