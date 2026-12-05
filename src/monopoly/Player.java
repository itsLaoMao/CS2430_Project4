package src.monopoly;

import java.util.Random;

/**
 * The class Player is the player in the Monopoly Board Game
 *
 * @author Benjamin Shaw
 */
public class Player {

    private boolean getOutOfJailChance;
    private boolean getOutOfJailCommC;
    private short exitJailTurnAmount;
    private int playerPosition;
    private static final Random RANDOM = new Random();

    public Player() {
        exitJailTurnAmount = 0;
        playerPosition = 0;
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
     * rollDice rolls the dice for the player
     *
     * @return the sum of the dice
     */
    public int rollDice() {

        // There is two uses of random to make 2 "random" numbers for
        // the dice.
        return rollDie() + rollDie();
    }

    /**
     * exitJailStrategyA always has you get out, but you use $50 if you don't have
     * a get out of jail card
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

    public void takeTurn(int playerPosition){
        this.playerPosition = playerPosition;
    }

    /**
     * rollDie rolls a die
     *
     * @return a number from 1 to 6
     */
    private int rollDie() {
        return RANDOM.nextInt(6) + 1;
    }
}