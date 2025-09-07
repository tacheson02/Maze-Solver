import org.junit.*;
import static org.junit.Assert.*;

/**
 * Class to test the MazeSolver class.
 */
public class MazeSolverTest {
    // Object to be tested
    private MazeSolver runner;
    
    /**
     * Setup method will test constructor.
     * Constructor will test setter methods for variables.
     */
    @Before
    public void setUp() {
        runner = new MazeSolver("maze.txt");
    }


    /**
     * Tests bad input file.
     */
    @Test
    public void testBadInputFiled(){
        runner = new MazeSolver("mazejunk.txt");
    }

    /**
     * Tests getGrid.
     */
    @Test
    public void testGetGrid(){
        runner = new MazeSolver(null);
        assertArrayEquals(null, runner.getGrid());
    }

    /**
     * Tests getStartPosition.
     */
    @Test
    public void testGetStartPosition(){
        Position test = new Position(0, 0);
        assertTrue(runner.getStartPosition().getCol() == test.getCol());
        assertTrue(runner.getStartPosition().getRow() == test.getRow());
    }

    /**
     * Tests getTargetPosition.
     */
    @Test
    public void testGetTargetPosition(){
        Position test = new Position(4, 4);
        assertTrue(runner.getTargetPosition().getCol() == test.getCol());
        assertTrue(runner.getTargetPosition().getRow() == test.getRow());
    }

    /**
     * Tests positionIsTarget.
     */
    @Test
    public void testPositionIsTarget(){
        Position test = new Position(0, 0);
        assertFalse(runner.positionIsTarget(test));
    }

    /**
     * Tests getPositionIsValid.
     */
    @Test
    public void testPositionIsValid(){
        Position test = new Position(1, 1);
        Position test2 = new Position(1, 2);
        assertTrue(runner.positionIsValid(test));
        assertTrue(runner.positionIsValid(test2));
    }

    /**
     * Tests getPositionIsValid false.
     */
    @Test
    public void testPositionIsValidFalse(){
        Position test = new Position(-1, 1);
        assertFalse(runner.positionIsValid(test));
    }

    /**
     * Tests getPositionIsAvailable.
     */
    @Test
    public void testPositionIsAvailable(){
        Position test = new Position(1, 1);
        assertTrue(runner.positionIsAvailable(test));
        runner = new MazeSolver("mazeg.txt");
        assertTrue(runner.positionIsAvailable(test));
    }

    /**
     * Tests getPositionIsAvailable False.
     */
    @Test
    public void testPositionIsAvailableFalse(){
        Position test = new Position(-1, 1);
        Position test2 = new Position(0, 0);
        assertFalse(runner.positionIsAvailable(test));
        runner = new MazeSolver("maze-dead.txt");
        assertFalse(runner.positionIsAvailable(test2));
    }

    /**
     * Tests getPositionHasGold.
     */
    @Test
    public void testPositionHasGold(){
        Position test = new Position(1, 2);
        assertTrue(runner.positionHasGold(test));
    }

    /**
     * Tests getPositionHasGold False.
     */
    @Test
    public void testPositionHasGoldFalse(){
        Position test = new Position(-1, 1);
        Position test2 = new Position(0, 0);
        assertFalse(runner.positionHasGold(test));
        runner = new MazeSolver("maze-dead.txt");
        assertFalse(runner.positionHasGold(test2));
    }

    /**
     * Tests markVisited False.
     */
    @Test
    public void testMarkVisitedFalse(){
        Position test = new Position(-1, 1);
        try {
            runner.markAsVisited(test);
        } catch (Exception e) {
            System.out.println("Didn't work");
        }
    }

    /**
     * Tests markPath False.
     */
    @Test
    public void testMarkPathFalse(){
        Position test = new Position(-1, 1);
        try {
            runner.markAsPath(test);
        } catch (Exception e) {
            System.out.println("Didn't work");
        }
    }
    
    /**
     * Tests traverse.
     */
    @Test
    public void testTraverse(){
        try {
            runner.traverse();
        } catch (Exception e) {
        }
    }

    /**
     * Tests pickupGoldCoins.
     */
    @Test
    public void testPickupGoldCoins(){
        try {
            assertEquals(2,runner.pickupGoldCoins());
        } catch (Exception e) {
        }
    }

    /**
     * Tests toString with assortment of mazes.
     */
    @Test
    public void testToString(){
        runner = new MazeSolver("maze.txt");
        runner.toString();
        try {
            runner.traverse();
        } catch (Exception e) {
        }
        runner.toString();
        runner = new MazeSolver("maze-dead.txt");
        runner.toString();
        try {
            runner.traverse();
        } catch (Exception e) {
        }
        runner.toString();
    }
}

