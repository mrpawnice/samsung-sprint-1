public class GridCell {
    Coordinate coordinate;
    GridCell(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    Coordinate getCoordinate() {
        return coordinate;
    }
    String getSymbol() {
        throw new NullPointerException();
    }
}

