public class RenderEngine {
    private static int cellWidth = 4;
    void drawBoard(GameBoard board) {
        if (board.getSize() == 0) {
            // nothing to render
            return;
        }
        StringBuilder builder = new StringBuilder();
        GridCell[][] grid = board.buildGrid();
        for (GridCell[] row: grid) {
            builder.append(buildRowSeparator(row.length)).append("\n");
            builder.append(buildRow(row)).append("\n");
        }
        builder.append(buildRowSeparator(grid[0].length));
        System.out.println(builder);
    }

    void drawPlayerStats(Player player) {
        System.out.println("Жизни: " + player.getHealth());
        System.out.println("Позиция (X, Y): " + (player.getCoordinate().x() + 1) + ", " + (player.getCoordinate().y() + 1));
    }

    void drawSeparator() {
        System.out.println();
        System.out.println("==================================");
        System.out.println();
    }

    // ========================================
    // PRIVATE
    // ========================================
    private static String buildRowSeparator(int size) {
        int spaceCount = cellWidth >= 3 ? 1 : 0;
        int linesCount = cellWidth - spaceCount * 2;

        String oneCellTop = " ".repeat(spaceCount) + "-".repeat(linesCount) + " ".repeat(spaceCount);

        return "+" + (oneCellTop + "+").repeat(size);
    }

    private static String buildRow(GridCell[] symbols) {
        StringBuilder builder = new StringBuilder();
        builder.append("|");
        for (GridCell cell: symbols) {
            builder.append(buildCellContent(cell.getSymbol())).append("|");
        }
        return builder.toString();
    }
    private static String buildCellContent(String symbol) {
        // if the symbol is too big... then just trim it
        if (symbol.length() >= cellWidth) {
            return symbol.substring(0, cellWidth);
        }

        // calculate proper spacing
        int totalSpace = cellWidth - symbol.length();

        // the spacing must be integer, the console isn't a GUI with float coordinates
        int leftSpace = totalSpace / 2;
        int rightSpace = totalSpace - leftSpace;

        return " ".repeat(leftSpace) + symbol + " ".repeat(rightSpace);
    }
}
