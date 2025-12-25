import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        public Void initGame(int N) {
            int r= N;
            int c= N;
            int[][] area = new int[N][N/2];
           Player a = new Player("A", area);
           Player b = new Player("B", area);
        }

        public void addShip(int id, int size, int ax, int ay, int bx, int by, Player a, Player b) {
            Set<Coordinates> shipCoordinatesA = new HashSet<>();
            Set<Coordinates> shipCoordinatesB = new HashSet<>();
                    for(int i=0; i<size; i++) {
                       for(int j=0; j<size; j++) {
                           Coordinates c = new Coordinates(ax, ay);
                           shipCoordinatesA.add(c);
                       }
                    }

            for(int i=0; i<size; i++) {
                for(int j=0; j<size; j++) {
                    Coordinates c = new Coordinates(bx, by);
                    shipCoordinatesB.add(c);
                }
            }

            // add ship to player
            Ship shipA = new Ship(id, size, shipCoordinatesA);
            Ship shipB = new Ship(id, size, shipCoordinatesB);
            a.addAhip(shipA);
            b.addShip(shipB);
        }

       public void start(Player a, Player b, int n) {
            Set<Coordinates> hitCoordinatesA = new HashSet<>();
            Set<Coordinates> hitCoordinatesB = new HashSet<>();

            for(int i=0; i< n; i++) {
                for(int j=0; j< n; j++) {
                    Coordinates coord = new Coordinates(i, j);

                  //  a-> hit
                    if(b.shipCoordinates.contains(coord)) {
                        System.out.println("Missile fired at " + i +","+ j) +
                                " “Hit”. PlayerB’s ship with id " + b.ship.id + " is hit.");
                    } else {
                        System.out.println("Missile fire Missed at " + i +","+ j));
                        hitCoordinatesA.add(new Coordinates(i, j));
                    }

                    // b-hit
                    if(a.shipCoordinates.contains(coord)) {
                        System.out.println("Missile fired at " + i +","+ j) +
                                " “Hit”. PlayerA’s ship with id " + a.ship.id + " is hit.");
                    } else {
                        System.out.println("Missile fire Missed at " + i +","+ j));
                        hitCoordinatesB.add(new Coordinates(i, j));
                    }
                }
            }

        }
    }
}