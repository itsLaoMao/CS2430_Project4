package src.monopoly;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Driver {
    private final JailStrategy strategy;
    private final Board board;
    private final Player player;
    private LandingCount landingCount = new LandingCount();
    private final Deck<ChanceCard> chanceDeck;
    private final Deck<CommunityChestCard> communityChestDeck;

    public Driver(JailStrategy strategy) {
        this.strategy = strategy;
        board = new Board();
        player = new Player();
        chanceDeck = new Deck<>(ChanceCard.values());
        communityChestDeck = new Deck<>(CommunityChestCard.values());
    }

    public void run(int turns) {
        landingCount.resetLandingCounts();
        for (int i = 0; i < turns; i++) {
            takeTurn();
        }
    }

    private void takeTurn() {
        landingCount.trackPlayerTurn();
        player.resetDoublesCounter();
        if (player.isInJail()) {
            jailTurn();
        } else {
            normalTurn();
        }
    }

    private void normalTurn() {
        do {
            int diceRoll = player.rollDice();
            if (player.getDoublesCounter() == 3) {
                goToJail();
            } else {
                player.setPlayerPosition(board.checkBound(player.getPlayerPosition() + diceRoll));
                resolveSpace();
            }
            landingCount.trackPlayerLanding(player.getPlayerPosition());
        } while (player.getRolledDoubles() && !player.isInJail());
    }

    private void resolveSpace() {
        switch (board.getTileType(player.getPlayerPosition())) {
            case CHANCE:
                if (resolveChance()) {
                    resolveSpace();
                }
                break;
            case COMMUNITY_CHEST:
                if (resolveCommunityChest()) {
                    resolveSpace();
                }
                break;
            case GO_TO_JAIL:
                goToJail();
                break;
            default:
                break;
        }
    }

    private boolean resolveChance() {
        ChanceCard drawnCard = chanceDeck.draw();
        if (drawnCard != ChanceCard.GET_OUT_OF_JAIL_FREE) {
            chanceDeck.discard(drawnCard);
        }
        return switch (drawnCard) {
            case GET_OUT_OF_JAIL_FREE -> {
                player.addGetOutOfJailFreeCardChance();
                yield false;
            }
            case ADVANCE_TO_BOARDWALK -> {
                player.setPlayerPosition(Board.BOARD_WALK_INDEX);
                yield true;
            }
            case ADVANCE_TO_GO -> {
                player.setPlayerPosition(Board.GO_INDEX);
                yield true;
            }
            case ADVANCE_TO_ILLINOIS_AVENUE -> {
                player.setPlayerPosition(Board.ILLINOIS_AVENUE_INDEX);
                yield true;
            }
            case ADVANCE_TO_ST_CHARLES_PLACE -> {
                player.setPlayerPosition(Board.ST_CHARLES_PLACE_INDEX);
                yield true;
            }
            case ADVANCE_TO_READING_RAILROAD -> {
                player.setPlayerPosition(Board.READING_RAILROAD_INDEX);
                yield true;
            }
            case ADVANCE_TO_NEAREST_RAILROAD_ONE, ADVANCE_TO_NEAREST_RAILROAD_TWO -> {
                player.setPlayerPosition(nearestTile(TileType.RAILROAD));
                yield true;
            }
            case ADVANCE_TO_NEAREST_UTILITY -> {
                player.setPlayerPosition(nearestTile(TileType.UTILITY));
                yield true;
            }
            case GO_BACK_THREE_SPACES -> {
                player.setPlayerPosition(board.checkBound(player.getPlayerPosition() - 3));
                yield true;
            }
            case GO_TO_JAIL -> {
                goToJail();
                yield false;
            }
            case BANK_DIVIDEND, GENERAL_REPAIRS,
                 SPEEDING_FINE, CHAIRMAN_OF_THE_BOARD,
                 BUILDING_LOAN_MATURES -> false;
        };
    }

    private boolean resolveCommunityChest() {
        CommunityChestCard drawnCard = communityChestDeck.draw();
        if (drawnCard != CommunityChestCard.GET_OUT_OF_JAIL_FREE) {
            communityChestDeck.discard(drawnCard);
        }
        return switch (drawnCard) {
            case ADVANCE_TO_GO -> {
                player.setPlayerPosition(Board.GO_INDEX);
                yield true;
            }
            case GET_OUT_OF_JAIL_FREE -> {
                player.addGetOutOfJailFreeCardCommC();
                yield false;
            }
            case GO_TO_JAIL -> {
                goToJail();
                yield false;
            }
            case BANK_ERROR, DOCTORS_FEE, SALE_OF_STOCK, HOLIDAY_FUND, INCOME_TAX_REFUND,
                 BIRTHDAY, LIFE_INSURANCE, HOSPITAL_FEES, SCHOOL_FEES, CONSULTANCY_FEE,
                 STREET_REPAIRS, BEAUTY_CONTEST, INHERITANCE -> false;
        };
    }

    private int nearestTile(TileType tileType) {
        int index = board.checkBound(player.getPlayerPosition() + 1);
        while (tileType != board.getTileType(index)) {
            index++;
            index = board.checkBound(index);
        }
        return index;
    }

    private void goToJail() {
        player.setPlayerPosition(Board.JAIL_INDEX);
        player.setInJail(true);
    }

    private void jailTurn() {
        int jailRoll = 0;
        JailOutcome outcome;
        if (strategy == JailStrategy.A) {
            outcome = player.exitJailStrategyA();
        } else {
            jailRoll = player.rollDice();
            outcome = player.exitJailStrategyB();
        }
        switch (outcome) {
            case STAYED_IN_JAIL -> {
                landingCount.trackPlayerLanding(player.getPlayerPosition());
            }
            case ROLLED_DOUBLES, FORCE_PAID_FINE -> {
                player.setInJail(false);
                player.setPlayerPosition(board.checkBound(player.getPlayerPosition() + jailRoll));
                resolveSpace();
                landingCount.trackPlayerLanding(player.getPlayerPosition());
            }
            case USED_CHANCE_CARD -> {
                chanceDeck.discard(ChanceCard.GET_OUT_OF_JAIL_FREE);
                leaveJailAndTakeNormalTurn();
            }
            case USED_COMMUNITY_CARD -> {
                communityChestDeck.discard(CommunityChestCard.GET_OUT_OF_JAIL_FREE);
                leaveJailAndTakeNormalTurn();
            }
            case PAID_FINE -> {
                leaveJailAndTakeNormalTurn();
            }
            default -> {
                throw new IllegalStateException("Unhandled jail outcome: " + outcome);
            }
        }
    }

    private void leaveJailAndTakeNormalTurn() {
        player.setInJail(false);
        player.resetDoublesCounter();
        normalTurn();
    }

    public void results() {
        System.out.println("Results: Strategy " + strategy);
        System.out.printf("%-4s %-24s %10s %10s %10s%n",
                "#", "Tile", "Landings", "%Landings", "%Turns");

        for (int i = 0; i < Board.BOARD_SIZE; i++) {
            System.out.printf("%-3d %-24s %10d %9.2f%% %9.2f%%%n",
                    i,
                    board.getTileName(i),
                    landingCount.getLandingCount(i),
                    landingCount.percentageOfLandings(i),
                    landingCount.percentageOfTurns(i));
        }

        System.out.println("Player Turns:   " + landingCount.getTotalMovesMade());
        System.out.println("Total Landings: " + landingCount.getTotalLanding());
        System.out.println();
    }

    public void saveCsv(String fileName, int simulation) throws IOException {
        File file = new File(fileName);
        boolean writeHeader = !file.exists() || file.length() == 0;

        // true = append to the end of the file instead of overwriting it
        try (PrintWriter out = new PrintWriter(new FileWriter(file, true))) {
            if (writeHeader) {
                out.println("Strategy, Simulation, N, index, Tile, Count, Percent of Landings, Percent of Turns");
            }
            for (int i = 0; i < Board.BOARD_SIZE; i++) {
                out.printf( "%s,%d,%d,%d,\"%s\",%d,%.4f,%.4f%n",
                        strategy,
                        simulation,
                        landingCount.getTotalMovesMade(),
                        i,
                        board.getTileName(i),
                        landingCount.getLandingCount(i),
                        landingCount.percentageOfLandings(i),
                        landingCount.percentageOfTurns(i));
            }
        }
    }
}

