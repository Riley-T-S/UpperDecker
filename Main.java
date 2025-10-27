import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        // Specifying the input and output file path
        String inputFile = "input.txt";
        String outputFile = "output.txt";

        // Call method to process the files
        bookReader(inputFile, outputFile);
    }

    public static void bookReader(String inputFile, String outputFile) {
        StringBuilder fileContent = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            // Read file line by line
            while ((line = reader.readLine()) != null) {
                // Remove spaces from the line and append to the StringBuilder
                fileContent.append(line.replaceAll(" ", ""));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Write the modified content to a new file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write(fileContent.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("File processed and saved as " + outputFile);
    }

}

//read a text file, remove spaces, save