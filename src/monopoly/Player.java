package src.monopoly;

import java.util.Random;

/**
 * <p>The class Player is the player in the Monopoly Board Game.
 * When you instantiate the class it has no values you need to
 * pass in because the program handles that for you.  The
 * methods make it so you can change those values.<p>
 *
 * <p>There are 6 methods, 5 of them are public while the last one is
 * private.<p>
 *
 * <p>The first two public methods are addGetOutOfJailFreeCardChance
 * & addGetOutOfJailFreeCardCommC which adds a get out of jail free
 * cards to the player.  Next there are exitJailStrategyA &
 * exitJailStrategyB that are the different exit jail strategies.
 * Last of the public classes there is the rollDice method that rolls
 * the dice.<p>
 *
 * <p>The private method is the roll die method that just rolls a
 * single die.<p>
 *
 * @author Benjamin Shaw
 */
public class Player {

    private boolean getOutOfJailChance;
    private boolean getOutOfJailCommC;
    private int exitJailTurnAmount;
    private Random rand = new Random();

    /*
     * Player Instantiates the class with predefined variables
     */
    public Player() {
        getOutOfJailChance = false;
        getOutOfJailCommC = false;
        exitJailTurnAmount = 0;
    }

    /**
     * Adding the Chance get out of jail free card
     */
    public void addGetOutOfJailFreeCardChance(){
        // you cannot have more than 1 get out of jail free card of this type.
        if (getOutOfJailChance) {
            throw new IllegalArgumentException("You cannot have a second get out of jail Chance card!");
        }
        getOutOfJailChance = true;
    }

    /**
     * Adding the Community Chest get out of jail free card
     */
    public void addGetOutOfJailFreeCardCommC() {
        // you cannot have more than 1 get out of jail free card of this type.
        if (getOutOfJailCommC) {
            throw new IllegalArgumentException("You cannot have a second get out of jail Community Chest card!");
        }
        getOutOfJailCommC = true;
    }

    /**
     * exitJailStrategyA always has you get out, but you use $50 if you don't have
     * a get out of jail card.
     *
     * @return true
     */
    public Boolean exitJailStrategyA(){

        // checking if there is a get out of jail chance card
        if (getOutOfJailChance)
            getOutOfJailChance = false;

        //checking if there is a get out of jail Comm Chest card
        else if (getOutOfJailCommC)
            getOutOfJailCommC = false;

        // returning true for all instances
        return true;
    }

    /**
     * exitJailStrategyB has you go through all different strategies to not use any money.
     * You start with your get out of jail free card(s) if you have any and then roll
     * until you are in jail longer than 3 turns and are forced to pay $50 to get out.
     *
     * @return false unless the conditions meet
     */
    public Boolean exitJailStrategyB(){

        // checking the get out of jail Chance card and using it
        if (getOutOfJailChance) {

            exitJailTurnAmount = 0;
            getOutOfJailChance = false;
            return true;

        }
        // checking the get out of jail Community Chest card and using it
        else if (getOutOfJailCommC) {

            exitJailTurnAmount = 0;
            getOutOfJailCommC = false;
            return true;

        }
        // checking the amount of turns done if it is < 3 times
        else if (exitJailTurnAmount == 3) {

            exitJailTurnAmount = 0;
            return true;

        }
        // rolling the dice for doubles
        else if (rollDie() == rollDie()){

            exitJailTurnAmount = 0;
            return true;
        }

        // Staying in jail
        exitJailTurnAmount ++;
        return false;
    }

    /**
     * rollDice rolls the dice for the player.  It returns an array to
     * then have the user to find the sum and see if the dice are doubles.
     *
     * @return the numbers of the two dice
     */
    public int[] rollDice() {
        // There is two uses of random to make 2 "random" numbers for
        // the dice.
        return new int[]{rollDie(), rollDie()};
    }

    /**
     * rollDie rolls a die
     *
     * @return a number from 1 to 6
     */
    private int rollDie() {

        return rand.nextInt(5) + 1;
    }
}