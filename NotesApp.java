import java.io.*;
import java.util.Scanner;

public class NotesApp {

    static final String FILE_NAME = "notes.txt";

    public static void addNote() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true); // append mode
            BufferedWriter bw = new BufferedWriter(fw);

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter your note: ");
            String note = sc.nextLine();

            bw.write(note);
            bw.newLine();

            bw.close();
            System.out.println("Note added successfully!");

        } catch (IOException e) {
            System.out.println("Error writing file!");
        }
    }

    public static void viewNotes() {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                System.out.println("No notes found!");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            System.out.println("\n--- Your Notes ---");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("------------------");

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file!");
        }
    }

    public static void deleteNotes() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, false); // overwrite file
            fw.write("");
            fw.close();

            System.out.println("All notes deleted successfully!");

        } catch (IOException e) {
            System.out.println("Error deleting notes!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n===== Notes App =====");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Delete All Notes");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addNote();
                    break;
                case 2:
                    viewNotes();
                    break;
                case 3:
                    deleteNotes();
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}