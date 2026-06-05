public abstract class GridCell {
    Coordinate coordinate;
    GridCell(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    Coordinate getCoordinate() {
        return coordinate;
    }
    abstract String getSymbol();
}

