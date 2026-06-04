public class Player extends GridCell {
    private int health;

    Player(Coordinate coordinate) {
        super(coordinate);
        this.health = 3;
    }

    int getHealth() {
        return this.health;
    }
    void takeDamage() {
        this.health -= 1;
    }

    @Override
    String getSymbol() {
        return "Гг";
    }
}
