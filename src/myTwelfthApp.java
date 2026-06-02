import java.io.*;
import java.util.Scanner;

public class myTwelfthApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            try {

                System.out.print("Enter input file path: ");
                String inputFile = scanner.nextLine();

                File file = new File(inputFile);

                if (!file.exists()) {
                    System.out.println("File does not exist!");
                    continue;
                }

                System.out.print("Enter output file path: ");
                String outputFile = scanner.nextLine();

                BufferedReader reader =
                        new BufferedReader(new FileReader(file));

                int lineCount = 0;

                while (reader.readLine() != null) {
                    lineCount++;
                }

                reader.close();

                System.out.println("Number of lines: " + lineCount);

                BufferedWriter writer =
                        new BufferedWriter(new FileWriter(outputFile));

                writer.write("File name: " + file.getName());
                writer.newLine();
                writer.write("Number of lines: " + lineCount);

                writer.close();

                System.out.println("Result saved successfully.");

                break;

            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}