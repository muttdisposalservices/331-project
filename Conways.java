public class Conways {
    private Grid grid;
    private int sideLength;
    
    public Conways(Grid grid) {
        this.grid = grid;
        this.sideLength = grid.getSideLength();
    }

    public Grid runSimulation() {
        int[][] currentStates = grid.getCurrentGrid();
        int[][] tempState = new int[sideLength][sideLength];

        for (int i = 0; i < sideLength; i++) {
            for (int j = 0; j < sideLength; j++) {
                int[][] neighborhood = grid.getNeighborhood(i, j, 1);
                int[] flattenedNeighborhood = grid.flattenGrid(neighborhood);
                Grid test = new Grid(neighborhood);
                // System.out.println(test.toString());
                tempState[i][j] = getNextState(flattenedNeighborhood);
            }
        }

        Grid newGrid = new Grid(tempState);

        this.grid = newGrid;
        return newGrid;
    }

    @Override
    public String toString() {
        int[][] currentStates = grid.getCurrentGrid();
        String returnString = "";

        for (int i = 0; i < sideLength; i++) {
            returnString += "[";
            for (int j = 0; j < sideLength; j++) {
                returnString += String.valueOf(currentStates[i][j]);
            }
            returnString += "]\n";
        }

        return returnString;
    }

    private int getNextState(int[] neighborhood) {
        int liveNeighborCount = 0;
        for (int i = 0; i < neighborhood.length; i++) {
            if (i != 4 && neighborhood[i] == 1) liveNeighborCount++;
        }

        int checkCell = neighborhood[4];
        if (checkCell == 1) {
            if (liveNeighborCount == 3 || liveNeighborCount == 2) return 1;
            else return 0;
        } else {
            if (liveNeighborCount == 3) return 1;
        }

        return checkCell;
    }
}
