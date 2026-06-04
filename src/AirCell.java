public class AirCell extends GridCell {
    AirCell(Coordinate coordinate) {
        super(coordinate);
    }

    @Override
    String getSymbol() {
        return " ";
    }
}
