package src.monopoly;

import java.util.Arrays;

/**
 * This class records the results of one simulation, the amount turns and landings a player
 * makes. Counting the total landings, as well as how many times a player landed on
 * the 40 spots on the board
 * <p>
 * Turns and landings are counted seperately, as turns are not the same as landing. In one turn cycle
 * you are able to move at least 3 times in one turn, through the rolling of doubles or obtaining a card
 * that allows the player to move to another space or landing on spots such as Go to Jail.
 * <p>
 * This class is generated every simulation so that no values are carried over to the next simulation
 * previously this was inside the board class.
 * LandingCount
 */
public class LandingCount {

    private final long[] landingCounts = new long[Board.BOARD_SIZE];
    private long totalMovesMade;
    private long totalLandings;

    /**
     * records the landing spot as a counter on the given tile
     * need to be emphasized that this does not count as a turn.
     * turns and landing on a tile multiple instances are independent of each other
     *
     * @param index int
     */
    public void trackPlayerLanding(int index) {
        landingCounts[index]++;
        totalLandings++;
    }

    //increments the turn counter by one, called once per takeTurn() in Driver
    public void trackPlayerTurn() {
        totalMovesMade++;
    }

    public long getLandingCount(int index) {
        return landingCounts[index];
    }

    public long getTotalMovesMade() {
        return totalMovesMade;
    }

    public long getTotalLanding() {
        return totalLandings;
    }

    // percentages of the landings and turns where count/n finds out probabilities of how many times a player will end up on a specific square
    public double percentageOfTurns(int index) {
        return 100.0 * landingCounts[index] / totalMovesMade;
    }

    public double percentageOfLandings(int index) {
        return 100.0 * landingCounts[index] / totalLandings;
    }

    public void resetLandingCounts() {
        Arrays.fill(landingCounts, 0);
        totalLandings = 0;
        totalMovesMade = 0;
    }

}