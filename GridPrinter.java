import java.awt.Color;
import java.util.function.Supplier;

public class GridPrinter {

    private static final String RESET = "\u001B[0m";
    private static final String CLEAR_SCREEN_HOME = "\u001B[2J\u001B[H";
    private static final String HOME = "\u001B[H";

    private static final int[] ANT_ARROWS = { '^', '>', 'v', '<' };

    public static String home() {
        return HOME;
    }

    public static String clearScreen() {
        return CLEAR_SCREEN_HOME;
    }

    public static String render(Grid grid, int numStates) {
        return render(grid, numStates, -1, -1, 0);
    }

    public static String render(Grid grid, int numStates, LangtonsAnt ant) {
        return render(grid, numStates, ant.getAntRow(), ant.getAntCol(), ant.getDirection());
    }

    private static String render(Grid grid, int numStates, int antRow, int antCol, int antDir) {
        int[][] cells = grid.getCurrentGrid();
        int n = grid.getSideLength();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == antRow && j == antCol) {
                    sb.append(background(220, 40, 40)).append("\u001B[97m")
                      .append((char) ANT_ARROWS[antDir]).append(' ').append(RESET);
                } else {
                    Color c = colorFor(cells[i][j], numStates);
                    sb.append(background(c.getRed(), c.getGreen(), c.getBlue())).append("  ").append(RESET);
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    private static Color colorFor(int state, int numStates) {
        if (numStates <= 2) {
            return state == 0 ? new Color(235, 235, 235) : new Color(25, 25, 25);
        }
        return Color.getHSBColor((float) state / numStates, 0.85f, 0.95f);
    }

    private static String background(int r, int g, int b) {
        return "\u001B[48;2;" + r + ";" + g + ";" + b + "m";
    }

    public static void animate(Grid initial, int numStates, Supplier<Grid> stepper,
                               LangtonsAnt ant, int maxSteps, int delayMs) {
        Grid current = initial;
        System.out.print(CLEAR_SCREEN_HOME);
        for (int step = 0; maxSteps <= 0 || step <= maxSteps; step++) {
            System.out.print(HOME);
            System.out.print(ant != null ? render(current, numStates, ant) : render(current, numStates));
            System.out.println("Step " + step + (maxSteps > 0 ? " / " + maxSteps : "") + "      ");
            System.out.flush();
            if (maxSteps > 0 && step == maxSteps) break;
            sleep(delayMs);
            current = stepper.get();
        }
    }

    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
