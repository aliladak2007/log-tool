import java.io.File;                  // Import the File class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.Scanner;             // Import the Scanner class to read text file

public class Main {
    public static void main(String[] args) {
        File myObj = new File(args[0]);
        int noLines = 0;

        try (Scanner fileReader = new Scanner(myObj)) {

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                noLines++;

                Scanner sc = new Scanner(line);

                if (!sc.hasNext()) continue;
                String date = sc.next();
                if (!sc.hasNext()) continue;
                String time = sc.next();
                if (!sc.hasNext()) continue;
                String level = sc.next();
                if (!sc.hasNext()) continue;
                String source = sc.next();

                String message = sc.nextLine().trim();
                sc.close();

                // For now, just print the parsed result
                System.out.println(
                        "Date: " + date +
                                ", Time: " + time +
                                ", Level: " + level +
                                ", Source: " + source +
                                ", Message: " + message
                );

                // remove this break later to parse all lines
                break;
            }

            System.out.println("Total lines: " + noLines);

        } catch (FileNotFoundException e) {
            System.err.println("File not found.");
        }


    }
}
