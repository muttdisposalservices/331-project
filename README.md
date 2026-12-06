# Requirements
- Java, Python

# Usage
Setup:

javac *.java     

- Compile all .java files to be executed

java Main sideLength seed timeHorizon simulationType     

- Run the coordinator with these params. seed = 0 starts with a little temple and != 0 gives Gosper's Glider Gun. Conways is the only current simulationType

Collecting Output:

- Currently, Main and Conways don't write to log.txt, but render_life.py uses that for the nice output.

- As such, copy and paste the terminal output into log.txt, then run the following:

python render_life.py logFile flags   
- logFile is log.txt, outFile will be where the pretty results go

Flags:

- --animate      
Play in the terminal

- --delay        
Time between each animation step, must come after animate (ex. 0.1)

- --full
Keep all empty rows in the pretty output, used for showing the full grid

- --out outFile.txt
Send pretty output to specified file.