/**
 * MazeSolver solver code, based on code by Lewis & Chase.
 * Uses recursion to solve the puzzle.
 *
 * @author Tyler Acheson
 * @version April 09, 2025
 */
public class MazeSolver extends Maze
{
    private CELL[][] grid;
    private Position startPosition;
    private Position targetPosition;
    private int numRows;
    private int numCols;

    /**
     * Constructor for MazeSolver.
     * @param inFile file for the maze.
     */
    public MazeSolver(String inFile){
        try {
            readFile(inFile);
            if (grid != null) {
                numRows = grid.length;
                numCols = grid[0].length;
            }
        } catch (Exception e) {
        }
    }

    /**
     * Returns the internal grid (2d array).
     * @return 2d grid with CELL values
     */
    public CELL[][] getGrid() {
        return grid;
    }

    /**
     * Sets the internal grid (2d array).
     * @param g 2d grid
     */
    public void setGrid(CELL[][] g) {
        grid = g;
    }
    
    /**
     * Set the internal starting position for the traversals. 
     * This is the position passed to start the traversal of the map.
     * @param st position for the starting point of the traversal
     */
    public void setStartPosition(Position st) {
        startPosition = st;
    }

    /**
     * Return the internal starting position stored in this object.
     * @return start position
     */
    public Position getStartPosition() {
        return startPosition;
    }

    /**
     * Set the internal target position for the traversal.
     * @param ed position for the target point of the traversal
     */
    public void setTargetPosition(Position ed) {
        targetPosition = ed;
    }

    /**
     * Return the internal target position stored in this object.
     * @return target position
     */
    public Position getTargetPosition() {
        return targetPosition;
    }

    /**
     * Return true if position p is the same (equal) as the target position.
     * Returns false otherwise.
     * @param p position
     * @return true if position is the target position
     */
    public boolean positionIsTarget(Position p) {
        return p.equals(targetPosition);
    }

    /**
     * Return true if position p is valid. A valid position is one 
     * whose row is between 0 and numRows-1, and column is between 0 
     * and numCols-1.
     * @param p position
     * @return true if position is valid
     */
    public boolean positionIsValid(Position p) {
        return p.getRow() >= 0 && p.getRow() <= numRows-1 
            && p.getCol() >= 0 && p.getCol() <= numCols-1;
    }

    /**
     * Return true if position p is valid (as defined by positionIsValid)
     * and the position is either OPEN or has a GOLDCOIN.
     * @param p position
     * @return true if position is available
     */
    public boolean positionIsAvailable(Position p) {
        return positionIsValid(p) && 
            (grid[p.getRow()][p.getCol()] == CELL.OPEN ||
            grid[p.getRow()][p.getCol()] == CELL.GOLDCOIN);
    }

    /**
     * Return true if position p is valid (as defined by positionIsValid)
     *  and has a GOLDCOIN.
     * @param p position
     * @return true if position has a gold coin 
     */
    public boolean positionHasGold(Position p) {
        return positionIsValid(p) &&
            grid[p.getRow()][p.getCol()] == CELL.GOLDCOIN;
    }

    /**
     * Stores VISITED at position p in the internal grid. If p is not 
     * a valid position (as defined by positionIsValid), this should throw 
     * an exception (IllegalAccessException).
     * @param p position
     */
    public void markAsVisited(Position p) throws IllegalAccessException {
        if(!positionIsValid(p)) {
            throw new IllegalAccessException();
        }
        grid[p.getRow()][p.getCol()] = CELL.VISITED;
    }

    /**
     * Stores PATH at position p in the internal grid. If p is not a valid 
     * position (as defined by positionIsValid), this should throw an 
     * exception (IllegalAccessException).
     * @param p position
     */
    public void markAsPath(Position p) throws IllegalAccessException {
        if(!positionIsValid(p)) {
            throw new IllegalAccessException();
        }
        grid[p.getRow()][p.getCol()] = CELL.PATH;
    }

    /**
     * Traverse the maze recursively starting at the start position and continuing
     * until it reaches the target position. As positions are explored, they should 
     * be marked as VISITED. Upon returning from the recursive calls, this routine 
     * should mark the positions along the path from start to target as PATH. This 
     * routine returns true if it finds a path from start to target, false otherwise.
     * @param p position
     * @return true if it reaches the target position, false otherwise
     */
    public boolean traverse(final Position p) throws IllegalAccessException {
        //Base cases for not valid, visited or wall position
        if(!positionIsValid(p) || grid[p.getRow()][p.getCol()] == CELL.WALL ||
            grid[p.getRow()][p.getCol()] == CELL.VISITED) {
            return false;
        } else {
            //Mark the valid location as visited
            markAsVisited(p);
            //If the maze was solved return true
            if(positionIsTarget(p)) {
                return true;
            }
            //Recursive call to traverse the rest of the maze
            else {
                //Make new positions for each direction
                Position exploreUp = new Position(p.getRow()+1, p.getCol());
                Position exploreDown = new Position(p.getRow()-1, p.getCol());
                Position exploreLeft = new Position(p.getRow(), p.getCol()-1);
                Position exploreRight = new Position(p.getRow(), p.getCol()+1);
                //If any of the squares lead to the target mark it as a path
                if(traverse(exploreUp) || traverse(exploreDown) ||
                    traverse(exploreLeft) || traverse(exploreRight)) {
                    markAsPath(p);
                    return true;
                } else{
                    return false;
                }
            }
        }
    }

    /**
     * Traverse the maze recursively picking up coins available throughout the maze. 
     * This routine should traverse the full maze such that it collects all coins that 
     * are reachable. This routine returns the number of coins collected.
     * @param p position
     * @return the number of gold coins picked up
     */
    public int pickupGoldCoins(final Position p) throws IllegalAccessException {
        //Base cases for not valid, visited or wall position
        if(!positionIsValid(p) || grid[p.getRow()][p.getCol()] == CELL.WALL ||
            grid[p.getRow()][p.getCol()] == CELL.VISITED) {
            return 0;
        } else {
            //Create a counter for goldcoins
            int goldCounter = 0;
            //If the position has gold return 1
            if(positionHasGold(p)) {
                goldCounter = 1;
            }
            //Mark the valid location as visited
            markAsVisited(p);
            //Make new positions for each direction
            Position exploreUp = new Position(p.getRow()+1, p.getCol());
            Position exploreDown = new Position(p.getRow()-1, p.getCol());
            Position exploreLeft = new Position(p.getRow(), p.getCol()-1);
            Position exploreRight = new Position(p.getRow(), p.getCol()+1);
            //Increment gold coins
            goldCounter += pickupGoldCoins(exploreUp);
            goldCounter += pickupGoldCoins(exploreDown);
            goldCounter += pickupGoldCoins(exploreLeft);
            goldCounter += pickupGoldCoins(exploreRight);
            //Return gold counter
            return goldCounter;
        }
    }
}
