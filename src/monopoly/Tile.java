package src.monopoly;

public class Tile {
    private String name;
    private int landingCount;
    private TileType tileType;

    Tile(String name, int landingCount, TileType tileType) {
        this.name = name;
        this.landingCount = 0;
        this.tileType = tileType;
    }

    public String getName() {
        return name;
    }

    public int getLandingCount() {
        return landingCount;
    }

    public void increaseLandingCount() {
        this.landingCount += 1;
    }

    public TileType getTileType() {
        return tileType;
    }

    public void landingTracker() {
        landingCount++;
    }

    @Override
    public String toString() {
        return "Tile{" +
                "name='" + name + '\'' +
                ", landingCount=" + landingCount +
                '}';
    }
}

