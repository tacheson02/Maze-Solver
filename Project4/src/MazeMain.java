
public class MazeMain {

    public static void main(String[] args)
    {

        if (args.length == 0) {
            System.out.println("Usage:");
            System.out.println(" java MazeMain [-gui] inputfile");
            System.exit(1);
        }

        boolean gui = false;
        String inFile = null;
        for (int i = 0; i < args.length; i++) {
            if (args[i].equalsIgnoreCase("-gui"))
                gui = true;
            else
                inFile = args[i];
        }

        if (inFile == null) {
            System.out.println("Usage:");
            System.out.println(" java MazeMain [-gui] inputFile");
            System.exit(1);
        }

        if (gui) {
            GMazeSolver labyrinth = new GMazeSolver(inFile);
        }
        else {
            try {
                Maze maze = new MazeSolver(inFile);
                System.out.println("TRAVERSE Maze:\n"+maze);
                if (maze.traverse())
                    System.out.println("Maze solved\n"+maze);
                else
                    System.out.println("Maze NOT solved\n"+maze);

                maze = new MazeSolver(inFile);
                System.out.println("PICK UP COINS Maze:\n"+maze);
                int gold = maze.pickupGoldCoins();
                System.out.println("Picked up coins: "+gold+"\n"+maze);
            }
            catch (IllegalAccessException e)
            {
                e.printStackTrace(System.out);
            }
        }
    }
}
