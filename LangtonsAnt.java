public class LangtonsAnt {
    public static final int UP = 0;
    public static final int RIGHT = 1;
    public static final int DOWN = 2;
    public static final int LEFT = 3;

    private static final int[] ROW_DELTA = { -1, 0, 1, 0 };
    private static final int[] COL_DELTA = { 0, 1, 0, -1 };
    private static final char[] ANT_SYMBOLS = { '^', '>', 'v', '<' };

    private Grid grid;
    private int sideLength;
    private int antRow;
    private int antCol;
    private int direction;
    private int stepCount;

    public LangtonsAnt(Grid grid) {
        this(grid, grid.getSideLength() / 2, grid.getSideLength() / 2, UP);
    }

    public LangtonsAnt(Grid grid, int antRow, int antCol, int direction) {
        this.grid = grid;
        this.sideLength = grid.getSideLength();
        this.antRow = Math.floorMod(antRow, sideLength);
        this.antCol = Math.floorMod(antCol, sideLength);
        this.direction = Math.floorMod(direction, 4);
        this.stepCount = 0;
    }

    public Grid runSimulation() {
        int[][] currentStates = grid.getCurrentGrid();
        int[][] tempState = new int[sideLength][sideLength];
        for (int i = 0; i < sideLength; i++) {
            for (int j = 0; j < sideLength; j++) {
                tempState[i][j] = currentStates[i][j];
            }
        }

        int cellColor = tempState[antRow][antCol];

        // Turn: white -> right, black -> left
        if (cellColor == 0) {
            direction = (direction + 1) % 4;
        } else {
            direction = (direction + 3) % 4;
        }

        tempState[antRow][antCol] = 1 - cellColor;

        antRow = Math.floorMod(antRow + ROW_DELTA[direction], sideLength);
        antCol = Math.floorMod(antCol + COL_DELTA[direction], sideLength);

        stepCount++;
        Grid newGrid = new Grid(tempState);
        this.grid = newGrid;
        return newGrid;
    }

    public Grid getGrid() {
        return grid;
    }

    public int getAntRow() {
        return antRow;
    }

    public int getAntCol() {
        return antCol;
    }

    public int getDirection() {
        return direction;
    }

    public int getStepCount() {
        return stepCount;
    }

    @Override
    public String toString() {
        int[][] currentStates = grid.getCurrentGrid();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sideLength; i++) {
            sb.append("[");
            for (int j = 0; j < sideLength; j++) {
                if (i == antRow && j == antCol) {
                    sb.append(ANT_SYMBOLS[direction]);
                } else {
                    sb.append(currentStates[i][j]);
                }
            }
            sb.append("]\n");
        }
        return sb.toString();
    }
}
