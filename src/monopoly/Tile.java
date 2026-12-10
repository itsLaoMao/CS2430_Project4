package src.monopoly;

public class Tile {
    private final String name;
    private int landingCount;
    private final TileType tileType;

    Tile(String name, TileType tileType) {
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

    @Override
    public String toString() {
        return "Tile{" +
                "name='" + name + '\'' +
                ", landingCount=" + landingCount +
                '}';
    }
}

