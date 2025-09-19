import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * Class: CMSC203
 * Instructor: Professor Thai
 * Description: An extrasensory perception (ESP) game where the user guesses a color
 * chosen by the computer based on a list of colors read from a file.
 * Due: 09/18/2025
 * Platform/compiler: VsCode/ JDK 17
 * I pledge that I have completed the programming assignment
 * independently. I have not copied the code from a student or
 * any source. I have not given my code to any student.
 * Yousif Aluobaidy
 */
public class ESPGame {
    public static void main(String[] args) throws IOException {

        // setting up my final variables
        final int MAX_ROUNDS = 3;
        final int COLORS_OPTION_ONE = 16;
        final int COLORS_OPTION_TWO = 10;
        final int COLORS_OPTION_THREE = 5;

        // making the scanner and random generator
        Scanner keyboard = new Scanner(System.in);
        Random generator = new Random();
        boolean keepRunning = true; // for the main while loop, to keep the game going

        // this will hold the score from the last game played
        int lastGameScore = 0;

        System.out.println("CMSC203 Assignment1: Test your ESP skills!");
        System.out.println("Welcome to ESP - extrasensory perception!");

        // Main game loop starts here
        while (keepRunning) {
            // variables for the game, they reset every time you play again
            int menuChoice;
            int colorsToPlayWith = 0;
            int correctGuesses = 0;
            String fileName;

            // Display Menu
            System.out.println("\nWould you please choose one of the 4 options from the menu:");
            System.out.println("\n1. read and display on the screen first 16 names of colors of txt file.");
            System.out.println("2. read and display on the screen first 10 names of colors of txt file.");
            System.out.println("3. read and display on the screen first 5 names of colors of a txt file.");
            System.out.println("4. Exit from a program");

            // Loop to make sure the user enters a valid number 1-4
            while (true) {
                try {
                    System.out.print("Enter the option: ");
                    menuChoice = keyboard.nextInt();
                    if (menuChoice >= 1 && menuChoice <= 4) {
                        break; // Good input, so exit the loop
                    } else {
                        System.out.println("Error: Please enter a number between 1 and 4.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: Invalid input. Please enter a number.");
                    keyboard.next(); // clear the bad input
                }
            }
            keyboard.nextLine(); // need this to clear the scanner after nextInt()

            // Check what the user chose from the menu
            if (menuChoice == 1) {
                colorsToPlayWith = COLORS_OPTION_ONE;
            } else if (menuChoice == 2) {
                colorsToPlayWith = COLORS_OPTION_TWO;
            } else if (menuChoice == 3) {
                colorsToPlayWith = COLORS_OPTION_THREE;
            } else { // This means they picked 4 to exit
                // Start the exit process
                System.out.print("\nEnter your name: ");
                String username = keyboard.nextLine();
                System.out.print("Describe yourself: ");
                String userDescription = keyboard.nextLine();
                System.out.print("Due Date: ");
                String dueDate = keyboard.nextLine();

                // Show the final info on the screen
                System.out.println("Username: " + username);
                System.out.println("User Description: " + userDescription);
                System.out.println("Date: " + dueDate);

                // Write the same results to the text file
                PrintWriter outputFile = new PrintWriter("EspGameResults.txt");
                outputFile.println("Game Over");
                outputFile.println("You guessed " + lastGameScore + " out of " + MAX_ROUNDS + " colors correctly.");
                outputFile.println("Username: " + username);
                outputFile.println("User Description: " + userDescription);
                outputFile.println("Due Date: " + dueDate);
                outputFile.close();
                
                keepRunning = false; // this will stop the main while loop
                continue; // go back to the top of the loop, which will then end
            }

            // Ask the user to type in the file name
            System.out.print("Enter the filename: ");
            fileName = keyboard.nextLine();
            
            // Show the colors from the file
            System.out.println("\nThere are " + colorsToPlayWith + " colors from a file:");
            try {
                File colorFile = new File(fileName);
                Scanner fileReader = new Scanner(colorFile);
                for (int i = 0; i < colorsToPlayWith; i++) {
                    if (fileReader.hasNextLine()) {
                        System.out.println((i + 1) + " " + fileReader.nextLine());
                    }
                }
                fileReader.close();
            } catch (FileNotFoundException e) {
                System.out.println("Error: '" + fileName + "' not found. Please ensure the file is in the same directory.");
                continue; // go back to the main menu
            }

            // This loop is for the 3 rounds of the game
            for (int i = 1; i <= MAX_ROUNDS; i++) {
                System.out.println("\nRound " + i);
                System.out.println("\nI am thinking of a color.");
                System.out.println("Is it one of list of colors above?");

                // Pick a random number for the color
                int colorChoice = 1 + generator.nextInt(colorsToPlayWith);
                String computerColor = "";

                // Have to re-read the file to get the color since we can't use arrays
                try {
                    File colorFile = new File(fileName);
                    Scanner fileReader = new Scanner(colorFile);
                    for (int j = 1; j <= colorChoice; j++) {
                        computerColor = fileReader.nextLine();
                    }
                    fileReader.close();
                } catch (FileNotFoundException e) {
                    System.out.println("Error reading color file during the game.");
                    break; 
                }

                System.out.print("Enter your guess: ");
                String userGuess = keyboard.nextLine();

                System.out.println("\nI was thinking of " + computerColor + ".");

                // check if the guess was right, ignoring if it's uppercase or lowercase
                if (userGuess.equalsIgnoreCase(computerColor)) {
                    correctGuesses++;
                }
            }

            // Show the results for the game that just finished
            System.out.println("Game Over\n");
            System.out.println("You guessed " + correctGuesses + " out of " + MAX_ROUNDS + " colors correctly.");
            lastGameScore = correctGuesses; // save the score

            // Ask the user if they want to play another game
            System.out.print("\nWould you like to continue a Game? Type Yes/No\n");
            String continueChoice = keyboard.nextLine();
            if (!continueChoice.equalsIgnoreCase("yes")) {
                keepRunning = false; // user said no, so we'll stop the main loop
                // this is the same exit part from above, for when they say no here
                System.out.print("\nEnter your name: ");
                String username = keyboard.nextLine();
                System.out.print("Describe yourself: ");
                String userDescription = keyboard.nextLine();
                System.out.print("Due Date: ");
                String dueDate = keyboard.nextLine();

                // Print final info to screen
                System.out.println("Username: " + username);
                System.out.println("User Description: " + userDescription);
                System.out.println("Date: " + dueDate);

                // Write results to file
                PrintWriter outputFile = new PrintWriter("EspGameResults.txt");
                outputFile.println("Game Over");
                outputFile.println("You guessed " + lastGameScore + " out of " + MAX_ROUNDS + " colors correctly.");
                outputFile.println("Username: " + username);
                outputFile.println("User Description: " + userDescription);
                outputFile.println("Due Date: " + dueDate);
                outputFile.close();
            }
        }

        // close the scanner at the end
        keyboard.close();
    }
}
