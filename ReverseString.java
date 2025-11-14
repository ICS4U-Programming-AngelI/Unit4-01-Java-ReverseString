import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * This program reads words from an input text file,
 * reverses each word using recursion, and writes the
 * reversed words to an output file.
 *
 * Author: Angel
 * Version: 1.0
 * Since: 2025-11-13
 */
public final class ReverseString {

    /** Private constructor prevents instantiation. */
    private ReverseString() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Recursively reverses a given string.
     *
     * @param text The string to reverse.
     * @return The reversed string.
     */
    public static String reverseString(final String text) {
        if (text.isEmpty()) {
            return text;
        }
        return reverseString(text.substring(1)) + text.charAt(0);
    }

    /**
     * The main method of the program.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(final String[] args) {

        // the input and output file paths
        String inputFileName =
        "Unit4/Unit4-01/Unit4-01-Java-ReverseString/Input.txt";
        String outputFileName =
        "Unit4/Unit4-01/Unit4-01-Java-ReverseString/Output.txt";

        // Create File object for input
        File inputFile = new File(inputFileName);

        // it will help print the path for debugging
        System.out.println("Looking for file at: ");
        System.out.println("" + inputFile.getAbsolutePath());

        // checks if file exists
        if (!inputFile.exists()) {
            // if not found, print error message and exit
            System.out.println("Input file not found.");
            return; // exit
        }

        // Create list to hold words
        ArrayList<String> words = new ArrayList<>();

        // Try reading the input file
        try (Scanner fileScanner = new Scanner(inputFile)) {
            // Open input file
            while (fileScanner.hasNext()) { // Loop while there’s another word
                words.add(fileScanner.next()); // Read next word then add
            }
            // Handle missing file
        } catch (FileNotFoundException e) {
            // Print error message
            System.out.println("Error reading file.");
            return; // exit
        }

        // Check if file was empty
        if (words.isEmpty()) {
            // print  message if empty
            System.out.println("Input file is empty.");
            return;
        }

        // Try writing to the output file and open writer
        try (PrintWriter writer = new PrintWriter(outputFileName)) {
            // Loop through each word
            for (String word : words) {
                // Reverse the word using recursion
                String reversed = reverseString(word);
                // Write reversed word to file with space
                writer.println(reversed);
            }
            // no error print message
            System.out.println("Reversed words written to " + outputFileName);
            // Handle file writing error
        } catch (FileNotFoundException e) {
            // Print error message
            System.out.println("Error writing to file.");
        }

        // show that program is done
        System.out.println("Done.");
    }
}
