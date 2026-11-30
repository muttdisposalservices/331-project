hello hello yes yes

first make sure java is installed idk what version yet

then navigate to the project's directory, so if its "C:/Users/USER/Documents/331-project" then cd to that directory

in terminal:

javac *.java



This compiles every .java file to be executed

java Main [sideLength] [seed] [timeHorizon]

This executes Conway's Game of Life with grid size sideLength and number of steeps timHorizon

seed currently doesn't do anything because i'm manually seeding a starting grid but ill add it soon


seed might get set to a dictionary of useful seeds, e.g. starting with a glider gun or other starting conditions guaranteed to run indefinitely
