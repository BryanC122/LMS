import java.io.File;
import java.util.Scanner;

/*
Bryan Cordero
CEN3024C
2/7/2026
Main
This class contains the main method and controls the main part of the Library Management System.
It loads patron data from a file, displays a menu, and allows users to use the LMS.
*/

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LMS lms = new LMS();

        System.out.print("Enter path to patron data file: ");
        String filePath = scanner.nextLine();

        loadFromFile(filePath, lms);

        int choice;
        do {
            printMenu();
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addPatronCLI(scanner, lms);
                case 2 -> removePatronCLI(scanner, lms);
                case 3 -> lms.displayPatrons();
                case 4 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid option. Try again.");
            }

        } while (choice != 4);

        scanner.close();
    }

    /*
     loadFromFile
     Loads patrons from a formatted text file into the LMS.
     Parameters:
     path: file path entered by user
     lms: Library Management System instance
    */
    private static void loadFromFile(String path, LMS lms) {
        try {
            Scanner fileScanner = new Scanner(new File(path));

            while (fileScanner.hasNextLine()) {
                String[] parts = fileScanner.nextLine().split("-");

                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String address = parts[2];
                double fine = Double.parseDouble(parts[3]);

                if (String.valueOf(id).length() == 7 && fine >= 0 && fine <= 250) {
                    lms.addPatron(new Patron(id, name, address, fine));
                }
            }

            fileScanner.close();
            System.out.println("Patrons loaded successfully.\n");
            lms.displayPatrons();

        } catch (Exception e) {
            System.out.println("Error loading file. Check the file path or format.");
        }
    }
    /*
    printMenu
    Displays the main menu options for the Library Management System.
    */
    private static void printMenu() {
        System.out.println("\nLibrary Management System");
        System.out.println("1. Add Patron");
        System.out.println("2. Remove Patron");
        System.out.println("3. Display All Patrons");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }
    /*
    addPatronCLI
    Prompts the user for patron information through the command-line and tries
    to add it.
    Parameters:
    scanner: Scanner used to read user input
    lms: Library Management System instance
    */
    private static void addPatronCLI(Scanner scanner, LMS lms) {
        System.out.print("Enter 7-digit ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter address: ");
        String address = scanner.nextLine();

        System.out.print("Enter overdue fine (0.00 - 250.00): ");
        double fine = scanner.nextDouble();

        if (String.valueOf(id).length() != 7 || fine < 0 || fine > 250) {
            System.out.println("Invalid input. Please try again.");
            return;
        }

        if (!lms.addPatron(new Patron(id, name, address, fine))) {
            System.out.println("A patron with that ID already exists.");
        } else {
            System.out.println("Patron added successfully.");
            lms.displayPatrons();
        }
    }
    /*
    removePatronCLI
    Allows the user to remove an existing patron by entering a 7-digit ID
    number.
    Parameters:
    scanner: Scanner used to read user input
    lms: Library Management System instance
    */

    private static void removePatronCLI(Scanner scanner, LMS lms) {
        System.out.print("Enter patron ID to remove: ");
        int id = scanner.nextInt();

        if (lms.removePatron(id)) {
            System.out.println("Patron removed successfully.");
            lms.displayPatrons();
        } else {
            System.out.println("No patron found with that ID.");
        }
    }
}
