import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileScan {

    public static void main(String[] args) {
        File selectedFile;


        if (args.length > 0) {
            selectedFile = new File(args[0]);
            if (!selectedFile.exists() || !selectedFile.isFile()) {
                System.err.println("File not found: " + args[0]);
                return;
            }
        } else {

            JFileChooser chooser = new JFileChooser(new File("src"));
            chooser.setDialogTitle("Select a Text File");
            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected. Exiting...");
                return;
            }
        }


        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        System.out.println("Reading File Contents:\n");

        try (Scanner scanner = new Scanner(selectedFile)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line);
                lineCount++;
                if (!line.trim().isEmpty()) {
                    wordCount += line.trim().split("\\s+").length;
                }
                charCount += line.length();
            }

            System.out.println("\nSummary for file: " + selectedFile.getName());
            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}