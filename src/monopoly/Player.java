package src.monopoly;

import java.util.Random;

/**
 * <p>The class Player is the player in the Monopoly Board Game.
 * When you instantiate the class it has no values you need to
 * pass in because the program handles that for you.  The
 * methods make it so you can change those values.<p>
 *
 * <p>There are 6 methods and all 6 of them are public.<p>
 *
 * <p>The first two public methods are addGetOutOfJailFreeCardChance
 * & addGetOutOfJailFreeCardCommC which adds a get out of jail free
 * cards to the player.  Next there are exitJailStrategyA &
 * exitJailStrategyB that are the different exit jail strategies.
 * There is the rollDice method that rolls the dice.  The last
 * method is the checkDoubles method that checks if you got doubles
 * based on your last roll of the dice using the rollDice method.<p>
 *
 * @author Benjamin Shaw
 */
public class Player {

    private boolean getOutOfJailChance;
    private boolean getOutOfJailCommC;
    private int exitJailTurnAmount;
    private final Random rand;
    private int die1;
    private int die2;

    /**
     * Player Instantiates the class with predefined variables
     */
    public Player() {
        getOutOfJailChance = false;
        getOutOfJailCommC = false;
        exitJailTurnAmount = 0;
        rand = new Random();
        die1 = 0;
        die2 = 0;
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
     * exitJailStrategyA always has you get out, but you use $50 if you don't have
     * a get out of jail card.
     *
     * @return rolled number
     */
    public int exitJailStrategyA(){

        // checking if there is a get out of jail chance card
        if (getOutOfJailChance)
            getOutOfJailChance = false;

        //checking if there is a get out of jail Comm Chest card
        else if (getOutOfJailCommC)
            getOutOfJailCommC = false;

        // returning true for all instances
        return rollDice();
    }

    /**
     * exitJailStrategyB has you go through all different strategies to not use any money.
     * You start with your get out of jail free card(s) if you have any and then roll
     * until you are in jail longer than 3 turns and are forced to pay $50 to get out.
     *
     * @return rolled number to go or 0 to stay in jail
     */
    public int exitJailStrategyB(){

        int roll = rollDice();

        // checking the get out of jail Chance card and using it
        if (getOutOfJailChance) {

            exitJailTurnAmount = 0;
            getOutOfJailChance = false;
        }
        // checking the get out of jail Community Chest card and using it
        else if (getOutOfJailCommC) {

            exitJailTurnAmount = 0;
            getOutOfJailCommC = false;
        }
        // checking the amount of turns done if it is < 3 times
        else if (exitJailTurnAmount == 3) {

            exitJailTurnAmount = 0;
        }
        // rolling the dice for doubles
        else if (checkDoubles()) {

            exitJailTurnAmount = 0;
        } else {
            // Staying in jail
            roll = 0;
            exitJailTurnAmount ++;
        }

        // Staying in jail
        exitJailTurnAmount ++;
        return roll;
    }

    /**
     * rollDice rolls the dice for the player.  It returns an int to
     * get an answer.  To check if you got doubles you call the
     * checkDoubles method that uses the stored values that are
     * generated from rolling the dice.
     *
     * @return the numbers of the two dice
     */
    public int rollDice() {

        // There is two uses of random to make 2 "random" numbers for
        // the dice.
        die1 = rand.nextInt(6) + 1;
        die2 = rand.nextInt(6) + 1;

        return die1 + die2;
    }

    /**
     * Checking if there are doubles rolled after rolling the dice
     *
     * @return if dice equal each other
     */
    public boolean checkDoubles(){

        if (die1 == 0)
            throw new IllegalStateException("You have to roll your dice once before you can check for doubles.");

        return die1 == die2;
    }

}