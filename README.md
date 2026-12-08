# Simulations

Three 2D cellular automata run on a wrap-around grid:

| Type | Class | Description |
|------|-------|-------------|
| `Conways` | `Conways.java` | Conway's Game of Life |
| `LangtonsAnt` | `LangtonsAnt.java` | Langton's Ant |
| `Cyclic` | `Cyclic.java` | Cyclic cellular automaton |

# Requirements
- Java, Python

# Usage
### Setup:

javac *.java     

- Compile all .java files to be executed

java Main sideLength seed timeHorizon simulationType    

- Run the coordinator with these params. For Conway's ruleset, seed = 0 starts with a little temple and != 0 gives Gosper's Glider Gun.

Examples:
```
java Main 30 0 100 Conways
java Main 41 0 500 LangtonsAnt
java Main 30 7 200 Cyclic 6
```

### Collecting Output

- Currently, Main, LangtonsAnt, Cyclic, and Conways don't write to log.txt, but render_life.py uses that for the nice output.

- As such, copy and paste the terminal output into log.txt, then run the following:

python render_life.py logFile flags   
- logFile is log.txt, outFile will be where the pretty results go

### Flags

- --animate      
Play in the terminal

- --delay        
Time between each animation step, must come after animate (ex. 0.1)

- --full
Keep all empty rows in the pretty output, used for showing the full grid

- --out outFile.txt
Send pretty output to specified file.

### Rules

**Langton's Ant**: Cells are white (0) or black (1). The ant starts in the center facing up.
On a white cell it turns right, flips the cell, and moves forward. On a black cell it
turns left, flips the cell, and moves forward. After roughly 10,000 steps the ant
builds a repeating "highway" (on a grid large enough that it doesn't wrap around first).

**Cyclic**: Each cell has a state from 0 to `numStates - 1`. A cell advances to the next
state (wrapping from the last back to 0) if at least `threshold` of its neighbors are already
in that next state. Defaults: range 1, threshold 1, Moore neighborhood. The constructor
`Cyclic(grid, numStates, range, threshold, moore)` changes these. `Cyclic.randomGrid(sideLength, numStates, seed)`
builds a random starting grid.

### Terminal requirements
When running the simulations make sure to provide enough space on the screen for the terminal 
to allow the simulation to run smoothly. Do not scroll while the simulation is running as it 
may cause the simulation to bug out. Press "ctrl" + "c" to cancel any running simulation.
