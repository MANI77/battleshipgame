public class Ship {
    int id;
    int  size;
    int[][] coordinates;

    public Ship(int id, int size, int[][] coordinates) {
        this.id = id;
        this.size = size;
        this.coordinates = coordinates; // each coordinate has x and y
    }
}
