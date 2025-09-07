/**
 * Class for the position in the maze.
 * 
 * @author  Tyler Acheson
 * @version Apr 09, 2025
 */
public class Position {
    private int col;
    private int row;
    
    /**
     * Constructor for position class.
     * @param row Row variable
     * @param col Row column
     */
    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * Getter for row.
     * @return row variable.
     */
    public int getRow() {
        return row;
    }

    /**
     * Getter for column.
     * @return col variable.
     */
    public int getCol() {
        return col;
    }

    /**
     * Method check if arg is a position
     * and equal to this.
     * @param arg Position to check against
     * @return return true if arg is instance of position
     */
    public boolean equals(Object arg){
        if(arg instanceof Position){
            Position other = (Position) arg;
            return this.row == other.row && this.col == other.col;
        }
        return false;
    }

    /**
     * Overriden toString for position.
     * @Override
     * @return String version of position.
     */
    public String toString(){
        return "(" + row + ", " + col + ")";
    }
}
