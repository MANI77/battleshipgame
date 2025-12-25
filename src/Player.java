public class Player {
    String name;
    Ship ship;
    int[][] area;

    public String getName() {
        return name;
    }

    public Player(String name, int[][] area) {
        this.area = area;
        this.name = name;
    }


    public Player(String name, Ship ship, int areaSize) {
        this.area = new int[areaSize][areaSize];
        this.name = name;
        this.ship = ship;
    }

    public addShip(Ship ship) {
        this.ship = ship;
    }
}
