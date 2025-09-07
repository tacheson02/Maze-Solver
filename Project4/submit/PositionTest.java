import org.junit.*;
import static org.junit.Assert.*;

/**
 * Class to test the Position class.
 */
public class PositionTest {
    // Object to be tested
    private Position runner;
    
    /**
     * Setup method will test constructor.
     */
    @Before
    public void setUp() {
        runner = new Position(1,2);
    }

    /**
     * Tests getter for column variable.
     */
    @Test
    public void testGetCol(){
        assertEquals(2, runner.getCol());
    }

    /**
     * Tests getter for row variable.
     */
    @Test
    public void testGetRow(){
        assertEquals(1, runner.getRow());
    }

    /**
     * Tests equals method.
     */
    @Test
    public void testEquals(){
        assertTrue(runner.equals(runner));
    }

    /**
     * Tests equals method false.
     */
    @Test
    public void testEqualsFalse(){
        Position test = new Position(0,0);
        assertFalse(runner.equals(test));
        int test2 = 0;
        assertFalse(runner.equals(test2));
    }

    /**
     * Tests toString method.
     */
    @Test
    public void testToString(){
        assertEquals("(1, 2)", runner.toString());
    }
}
        