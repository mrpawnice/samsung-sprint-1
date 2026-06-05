
import java.util.*;

public class GameBoard {
    private int size;
    private int difficulty;
    private Monster[] monsters;
    private CastleCell castle;
    private Player player;

    GameBoard(int size, int maximumMonsters, int difficulty) {
        this.size = size;
        this.difficulty = difficulty;
        this.castle = new CastleCell(new Coordinate(InputHelper.RANDOM.nextInt(size), 0));
        this.player = new Player(new Coordinate(InputHelper.RANDOM.nextInt(size), size - 1));

        monsters = new Monster[]{};
        for (int i = 0; i < maximumMonsters; i++) {
            Coordinate coordinate = new Coordinate(InputHelper.RANDOM.nextInt(size), InputHelper.RANDOM.nextInt(size));
            // 50% chance for this to be a big monster
            Monster monster = InputHelper.RANDOM.nextInt(2) == 1 ? new BigMonster(coordinate) : new Monster(coordinate);
            boolean isOnCastle = coordinate.x() == this.castle.getCoordinate().x() && coordinate.y() == this.castle.getCoordinate().y();
            boolean isOnPlayer = coordinate.x() == this.player.getCoordinate().x() && coordinate.y() == this.player.getCoordinate().y();
            boolean isNotOnMonster = Arrays.stream(monsters).noneMatch(c -> c.getCoordinate().x() == coordinate.x() && c.getCoordinate().y() == coordinate.y());
            if (!isOnCastle && !isOnPlayer && isNotOnMonster) {
                monsters = Arrays.copyOf(monsters, monsters.length + 1);
                monsters[monsters.length - 1] = monster;
            }
        }
    }

    int getSize() {
        return size;
    }

    Player getPlayer() {
        return player;
    }

    int getDifficulty() {
        return difficulty;
    }

    boolean hasLost() {
        return player.getHealth() <= 0;
    }
    boolean hasWon() {
        return player.getCoordinate().x() == castle.getCoordinate().x() && player.getCoordinate().y() == castle.getCoordinate().y();
    }
    void movePlayerTo(Coordinate coordinate) {
        // kill the monster on the new coordinate
        monsters = Arrays.stream(monsters)
                .filter(monster -> coordinate.x() != monster.getCoordinate().x() || coordinate.y() != monster.getCoordinate().y())
                .toArray(Monster[]::new);

        player.coordinate = coordinate;
    }
    Optional<Monster> getMonsterAt(Coordinate coordinate) {
        return Arrays.stream(monsters).filter(c -> coordinate.x() == c.getCoordinate().x() && coordinate.y() == c.getCoordinate().y()).findFirst();
    }
    boolean canMovePlayerTo(Coordinate coordinate) {
        // out of bounds check
        if (coordinate.x() < 0 || coordinate.x() >= size || coordinate.y() < 0 || coordinate.y() >= size) {
            return false;
        }

        Coordinate coordinate1 = player.getCoordinate();

        // check delta
        int delta = Math.abs(coordinate.x() - coordinate1.x()) + Math.abs(coordinate.y() - coordinate1.y());
        return delta == 1;
    }

    GridCell[][] buildGrid() {
        GridCell[][] grid = new GridCell[size][size];

        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                grid[y][x] = new AirCell(new Coordinate(x, y));
            }
        }

        // 2. populate grid with data
        for (Monster monster: monsters) {
            grid[monster.getCoordinate().y()][monster.getCoordinate().x()] = monster;
        }
        grid[player.getCoordinate().y()][player.getCoordinate().x()] = player;
        grid[castle.getCoordinate().y()][castle.getCoordinate().x()] = castle;

        return grid;
    }
}
