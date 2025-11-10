public class ShipCell {
    private int x;
    private int y;
    private boolean shotStatus;

    public ShipCell(int x, int y){
        this.x = x;
        this.y = y;
        this.shotStatus = false;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean getShotStatus() {
        return shotStatus;
    }

    public void setShotStatus(boolean shotStatus) {
        this.shotStatus = shotStatus;
    }
}
