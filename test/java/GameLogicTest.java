import java.lang.reflect.Field;

/** Dependency-free regression tests; run with {@code java -ea GameLogicTest}. */
public final class GameLogicTest {
    private GameLogicTest() {}

    public static void main(String[] args) throws Exception {
        pieceDimensionsAndBlockCounts();
        pieceRotationReturnsToOriginalShape();
        newPieceCanBeGeneratedWithoutUiListener();
        collapsingRowMovesRowsAboveItDown();
        System.out.println("GameLogicTest: all tests passed");
    }

    private static void pieceDimensionsAndBlockCounts() {
        int[][] dimensions = {{1, 4}, {2, 2}, {3, 2}, {3, 2}, {3, 2}, {2, 3}, {2, 3}};
        Piece[] pieces = Piece.values();
        for (int i = 0; i < pieces.length; i++) {
            Piece piece = pieces[i];
            piece.init();
            equal(dimensions[i][0], piece.getWidth(), piece + " width");
            equal(dimensions[i][1], piece.getHeight(), piece + " height");
            equal(4, piece.getBlocks().length, piece + " block count");
        }
    }

    private static void pieceRotationReturnsToOriginalShape() {
        for (Piece piece : Piece.values()) {
            piece.init();
            String original = coordinates(piece);
            for (int i = 0; i < 4; i++) piece.rotate();
            equal(original, coordinates(piece), piece + " after four rotations");
        }
    }

    private static void newPieceCanBeGeneratedWithoutUiListener() {
        PlayingArea area = new PlayingArea();
        area.generateNewPiece();
    }

    private static void collapsingRowMovesRowsAboveItDown() throws Exception {
        PlayingArea area = new PlayingArea();
        Field field = PlayingArea.class.getDeclaredField("playingArea");
        field.setAccessible(true);
        Block[][] grid = (Block[][]) field.get(area);
        grid[PlayingArea.areaHeight - 2][0].setType(Block.FIXED_BLOCK);
        area.collapseRow(PlayingArea.areaHeight - 1);
        equal(Block.FIXED_BLOCK, grid[PlayingArea.areaHeight - 1][0].getType(), "row above collapsed row");
        equal(Block.NONE, grid[0][0].getType(), "new top row");
    }

    private static String coordinates(Piece piece) {
        StringBuilder result = new StringBuilder();
        for (Block block : piece.getBlocks()) result.append(block.getX()).append(',').append(block.getY()).append(';');
        return result.toString();
    }

    private static void equal(Object expected, Object actual, String message) {
        if (!expected.equals(actual)) throw new AssertionError(message + ": expected " + expected + ", got " + actual);
    }
}
