import java.io.*;
import java.util.*;
public class MyFile {
    private static final String FILE_NAME = "FILEOPERATION.txt";
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\nOperation:");
            System.out.println("1. Create or write to a file");
            System.out.println("2. Read from a file");
            System.out.println("3. Update a file");
            System.out.println("4. Read an updated file");
            System.out.println("5. Delete a file");
            System.out.println("6. Exit");
            System.out.println("Enter your choice:");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    writeFile(scanner);
                    break;
                case 2:
                    readFile();
                    break;
                case 3:
                    updateFile(scanner);
                    break;
                case 4:
                    readUpdatedFile();
                    break;
                case 5:
                    deleteFile();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");}}
        while (choice != 6);
        scanner.close();}
    private static void writeFile(Scanner scanner) {
        System.out.println("Enter the content to write to the file: ");
        String content = scanner.nextLine();
        try (FileWriter writer = new FileWriter(FILE_NAME, false)) {
            writer.write(content);
            System.out.println("File written successfully.");}
        catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());}
    }
    private static void readFile() {
        try (FileReader reader = new FileReader(FILE_NAME);
             BufferedReader bufferedReader = new BufferedReader(reader)) {
            String line;
            System.out.println("File contents:");
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());}
    }
    private static void updateFile(Scanner scanner) {
        System.out.println("Enter the content to append to the file:");
        String content = scanner.nextLine();

        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write("\n" + content);
            System.out.println("File updated successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());}
    }
    private static void readUpdatedFile() {
        try (FileReader reader = new FileReader(FILE_NAME);
             BufferedReader bufferedReader = new BufferedReader(reader)) {
            String line;
            System.out.println("File updated contents:");
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);}}
        catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());}
    }
    private static void deleteFile() {
        File file = new File(FILE_NAME);
        if (file.delete()) {
            System.out.println("File deleted successfully.");
        } else {
            System.out.println("Failed to delete the file.");}}
}
