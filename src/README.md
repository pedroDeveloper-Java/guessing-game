# Number Guessing Game

A simple command-line number guessing game developed in Java.

## Description

This application generates a random integer between 1 and 10 and challenges the user to guess it. After each attempt, the program provides hints indicating whether the target number is greater or smaller than the user's input until the correct number is found.


## Features

- Random number generation between 1 and 10 using `java.util.Random`.
- Interactive console input handling with `java.util.Scanner`.
- Input validation using exception handling (`InputMismatchException`) to prevent crashes when non-integer values are entered.
- Feedback hints guiding the player toward the correct number.

## Project Structure

- `Main.java`: Entry point of the application.
- `Guess.java`: Contains the core game logic, loop control, and input validation.

## Requirements

- Java Development Kit (JDK) 8 or higher.

## How to Run
## How to Run

1. Clone this repository:
   ```bash
   git clone https://github.com/pedroDeveloper-java/guessing-game.git
   ```
2. Navigate to the project directory:
   ```bash
   cd guessing-game
   ```
3. Compile the Java files:
   ```bash
   javac Main.java Guess.java
   ```
4. Run the application:
   ```bash
   java Main
   ```

## Example Usage

```text
Enter a number from 1-10: 5
The random number is greater than it.
Enter a number from 1-10: 8
The random number is smaller than it.
Enter a number from 1-10: 7
Congratulations!
```
