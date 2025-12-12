import java.util.ArrayList;
import java.util.Random;

public class Ref {
    public int qMiss = 0;
    public int qStrike = 0;
    public int tMiss = 0;
    public int tHit = 0;

    private int[][] mapState = new int[10][10];
    public final int isReady = 0;
    public final int isHit = 1;
    public final int isMiss = 2;
    public final int isSunk = 3;

    private ArrayList<Ship> ships = new ArrayList<Ship>();
    private Random rand =  new Random();

    public Ref() {
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                mapState[r][c] = isReady;
            }
        }
    }

    public ArrayList<Ship> getShips() {
        return ships;
    }

    public int tryHit(int x, int y) {
        //Did we already shoot here
        if (mapState[x][y] != isReady) {
            return mapState[x][y];
        }
        //Matches
        for (Ship s : ships) {
            if (s.hasPosition(x, y)) {
                s.shipHit(x, y);
                mapState[x][y] = isHit;
                tHit++;
                qMiss = 0;

                if (s.shipSunk()) {
                    mapState[x][y] = isSunk;
                }
                return mapState[x][y];
            }
        }
        //Missed
        mapState[x][y] = isMiss;
        tMiss++;
        qMiss++;
        if (qMiss == 5) {
            qStrike++;
            qMiss = 0;
        }
        return mapState[x][y];
    }

    public boolean validSetup(int startRow, int startCol, int size, boolean vert) {
        if (vert && startRow + size > 10) return false;
        if (!vert && startCol + size > 10) return false;

        for (int i = 0; i < size; i++) {
            int x, y;

            if (vert) {
                x = startRow + i;
                y = startCol;
            } else {
                x = startRow;
                y = startCol + i;
            }

            for (Ship s : ships) {
                if (s.hasPosition(x, y)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void placeShips() {
        int[] sizes = {5,4,3,3,2};

        for (int size : sizes) {
            boolean placed = false;

            while (!placed) {
                int startRow = rand.nextInt(10);
                int startCol = rand.nextInt(10);
                boolean vert = rand.nextBoolean();

                if (validSetup(startRow, startCol, size, vert)) {
                    Ship s = new Ship(size);

                    for (int i = 0; i < size; i++) {
                        int x, y;
                        if (vert) {
                            x = startRow + i;
                            y = startCol;
                        } else  {
                            x = startRow;
                            y = startCol + i;
                        }
                        s.addPosition(x, y);
                    }
                    ships.add(s);
                    placed = true;
                }
            }
        }
    }
}
