package src.monopoly;

public class Tile {
    private String name;
    private int landingCount;
    private TileType tileType;

    Tile(String name, int landingCount, TileType tileType) {
        this.name = name;
        this.landingCount = landingCount;
        this.tileType = tileType;
    }

    public String getName() {
        return name;
    }

    public int getLandingCount() {
        return landingCount;
    }

    public TileType getTileType() {
        return tileType;
    }

    public void landingTracker() {
        landingCount++;
    }
}

