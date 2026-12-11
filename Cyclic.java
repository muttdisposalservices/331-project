import java.util.Random;

public class Cyclic {

    private Grid grid;
    private int sideLength;
    private int numStates;
    private int range;
    private int threshold;
    private boolean moore;

    public Cyclic(Grid grid, int numStates) {
        this(grid, numStates, 1, 1, true);
    }

    public Cyclic(Grid grid, int numStates, int range, int threshold, boolean moore) {
        if (numStates < 2) throw new IllegalArgumentException("numStates must be at least 2");
        if (range < 1) throw new IllegalArgumentException("range must be at least 1");
        if (threshold < 1) throw new IllegalArgumentException("threshold must be at least 1");
        this.grid = grid;
        this.sideLength = grid.getSideLength();
        this.numStates = numStates;
        this.range = range;
        this.threshold = threshold;
        this.moore = moore;
    }

    public static Grid randomGrid(int sideLength, int numStates, long seed) {
        Random rng = new Random(seed);
        Grid g = new Grid(sideLength);
        for (int i = 0; i < sideLength; i++) {
            for (int j = 0; j < sideLength; j++) {
                g.setCell(i, j, rng.nextInt(numStates));
            }
        }
        return g;
    }

    public Grid runSimulation() {
        int[][] tempState = new int[sideLength][sideLength];
        for (int i = 0; i < sideLength; i++) {
            for (int j = 0; j < sideLength; j++) {
                int[][] neighborhood = grid.getNeighborhood(i, j, range);
                tempState[i][j] = getNextState(neighborhood);
            }
        }
        Grid newGrid = new Grid(tempState);
        this.grid = newGrid;
        return newGrid;
    }

    private int getNextState(int[][] neighborhood) {
        int center = range;
        int current = neighborhood[center][center];
        int successor = (current + 1) % numStates;

        int count = 0;
        for (int i = 0; i < neighborhood.length; i++) {
            for (int j = 0; j < neighborhood[i].length; j++) {
                if (i == center && j == center) continue;
                if (!moore && Math.abs(i - center) + Math.abs(j - center) > range) continue;
                if (neighborhood[i][j] == successor) count++;
            }
        }
        return count >= threshold ? successor : current;
    }

    public Grid getGrid() {
        return grid;
    }

    public int getNumStates() {
        return numStates;
    }

    @Override
    public String toString() {
        int[][] currentStates = grid.getCurrentGrid();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sideLength; i++) {
            sb.append("[");
            for (int j = 0; j < sideLength; j++) {
                sb.append(Character.forDigit(currentStates[i][j], 36));
            }
            sb.append("]\n");
        }
        return sb.toString();
    }
}
