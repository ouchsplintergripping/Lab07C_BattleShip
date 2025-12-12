import java.util.ArrayList;

public class Ship {
    private int size;
    private ArrayList<ShipCell> positions = new ArrayList<>();

    public Ship(int size){
        this.size = size;
    }

    public void addPosition(int x, int y) {
        positions.add(new ShipCell(x,y));
    }

    public boolean hasPosition(int x, int y){
        for (ShipCell c : positions) {
            if(c.getX() == x && c.getY() == y) {
                return true;
            }
        }
        return false;
    }

    public void shipHit(int x, int y){
        for (ShipCell c : positions) {
            if(c.getX() == x && c.getY() == y) {
                c.setShotStatus(true);
            }
        }
    }

    public boolean shipSunk() {
        for (ShipCell c : positions) {
            if (!c.getShotStatus()) return false;
        }
        return true;
    }
}
