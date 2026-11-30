import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int sideLength = Integer.parseInt(args[0]);
        long seed = Long.parseLong(args[1]);
        int timeHorizon = Integer.parseInt(args[2]);

        Grid grid = new Grid(sideLength);
        if (seed == 0) {
            grid = zeroGrid(grid);
        }

        grid.setCell(0, 1, 1);
        grid.setCell(1, 2, 1);
        grid.setCell(1, 0, 1);
        grid.setCell(1, 1, 1);
        System.out.println("Starting grid:");
        System.out.println(grid.toString());

        Conways sim = new Conways(grid);
        Grid simStep = sim.runSimulation();
        for (int step = 1; step < timeHorizon; step++) {
            simStep = sim.runSimulation();
            System.out.println(simStep.toString());
        }
        System.out.println("Final grid:");
        System.out.println(simStep);
    }

    public static Grid zeroGrid(Grid grid) {
        for (int i = 0; i < grid.getCurrentGrid().length; i++) {
            Arrays.fill(grid.getGridRow(i), 0);
        }
        return grid;
    }
}
