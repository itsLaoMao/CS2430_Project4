package src.monopoly;

import java.util.Random;

/**
 * <p>The class Player is the player in the Monopoly Board Game.
 * When you instantiate the class it has no values you need to
 * pass in because the program handles that for you.  The
 * methods make it so you can change those values.<p>
 *
 * <p>The first two public methods are addGetOutOfJailFreeCardChance
 * & addGetOutOfJailFreeCardCommC which adds a get out of jail free
 * cards to the player.  Next there are exitJailStrategyA &
 * exitJailStrategyB that are the different exit jail strategies.
 * There is the rollDice method that rolls the dice.  The last
 * method is the checkDoubles method that checks if you got doubles
 * based on your last roll of the dice using the rollDice method.<p>
 *
 * @author Benjamin Shaw & Gustavo
 */
public class Player {

    private boolean getOutOfJailChance;
    private boolean getOutOfJailCommC;
    private boolean inJail;
    private int turnsInJail;
    private int playerPosition;
    private boolean rolledDoubles;
    private static final Random RANDOM = new Random();

    private int doublesCounter = 0;

    /**
     * Player Instantiates the class with predefined variables
     */
    public Player() {
        turnsInJail = 0;
        playerPosition = 0;
    }

    /**
     * Adding the Chance get out of jail free card
     */
    public void addGetOutOfJailFreeCardChance(){
        // you cannot have more than 1 get out of jail free card of this type.
        if (getOutOfJailChance) {
            throw new IllegalStateException("You cannot have a second get out of jail Chance card!");
        }
        getOutOfJailChance = true;
    }

    /**
     * Adding the Community Chest get out of jail free card
     */
    public void addGetOutOfJailFreeCardCommC() {
        // you cannot have more than 1 get out of jail free card of this type.
        if (getOutOfJailCommC) {
            throw new IllegalStateException("You cannot have a second get out of jail Community Chest card!");
        }
        getOutOfJailCommC = true;
    }

    /**
     * Rolls two six-sided die and returns their sum.
     * Increments doublesCounter if doubles were rolled
     *
     * @return the sum of the dice
     */
    public int rollDice() {
        int die1 = RANDOM.nextInt(6) + 1;
        int die2 = RANDOM.nextInt(6) + 1;
        if (die1 == die2) {
            rolledDoubles = true;
            doublesCounter++;
        } else {
            rolledDoubles = false;
        }

        return die1 + die2;
    }

    /**
     * exitJailStrategyA always has you get out, but you use $50 if you don't have
     * a get out of jail card.
     *
     * @return rolled number
     */
    public JailOutcome exitJailStrategyA(){
        // checking if there is a get out of jail chance card
        if (getOutOfJailChance) {
            getOutOfJailChance = false;
            return JailOutcome.USED_CHANCE_CARD;
        }else if (getOutOfJailCommC) {
            getOutOfJailCommC = false;
            return JailOutcome.USED_COMMUNITY_CARD;
        }

        return JailOutcome.PAID_FINE;
    }

    /**
     * exitJailStrategyB has you go through all different strategies to not use any money.
     * You start with your get out of jail free card(s) if you have any and then roll
     * until you are in jail longer than 3 turns and are forced to pay $50 to get out.
     *
     * @return rolled number to go or 0 to stay in jail
     */
    public JailOutcome exitJailStrategyB(){
        if (getOutOfJailChance) {
            turnsInJail = 0;
            getOutOfJailChance = false;
            return JailOutcome.USED_CHANCE_CARD;
        }
        // checking the get out of jail Community Chest card and using it
        else if (getOutOfJailCommC) {
            turnsInJail = 0;
            getOutOfJailCommC = false;
            return JailOutcome.USED_COMMUNITY_CARD;
        }
        else if (getRolledDoubles()) {
            turnsInJail = 0;
            return JailOutcome.ROLLED_DOUBLES;
        }
        else if (turnsInJail == 2) {
            turnsInJail = 0;
            return JailOutcome.FORCE_PAID_FINE;
        }

        // Staying in jail
        turnsInJail ++;
        return JailOutcome.STAYED_IN_JAIL;
    }

    public int getPlayerPosition() {
        return playerPosition;
    }

    public void setPlayerPosition(int playerPosition) {
        this.playerPosition = playerPosition;
    }

    public void resetDoublesCounter() {
        doublesCounter = 0;
    }

    public boolean isInJail() {
        return inJail;
    }

    public void setInJail(boolean inJail) {
        this.inJail = inJail;
    }

    public int getDoublesCounter() {
        return doublesCounter;
    }

    public boolean getRolledDoubles() {
        return rolledDoubles;
    }
}