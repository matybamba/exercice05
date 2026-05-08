class Piece {
    protected int column;
    protected int row;
    Position position;

    boolean isValidMove(Position newPosition) {
        if (newPosition.row > 0 && newPosition.column > 0
                && newPosition.row <= 8 && newPosition.column <= 8) {
            return true;
        }
        return false;
    }
}