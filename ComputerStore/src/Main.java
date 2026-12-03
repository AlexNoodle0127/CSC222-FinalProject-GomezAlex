import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;


public class Main {

    // ========= This is where default paths for files are ==========
    private static final String DEFAULT_PATH = "src/data/component_lists.csv";
    private static final String OUTPUT_PATH = "src/data/final_data";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // This will check to see if the final_data directory exists
        try {
            Files.createDirectories(Paths.get(OUTPUT_PATH));
        } catch (IOException e) {
            System.out.println("Error F1: Could not create output path = " + e.getMessage());
        }

        // This is the default path for the CSV export
        String CSVPath = promptforCSVPath(sc);

        // This loads data from the CSV into the ArrayList used for Components
        ArrayList<Components> components = loadComponents(dataPath);

        // This prints the header, essentially the main thing you see before the data
        printBanner(dataPath, components.size());


        // The Main Menu loop
        int choice;
        do {
            printMenu();
            choice = readInt(sc, "<> > ");
            System.out.println();
            switch (choice) {
                case 1 -> listAllComponents(components);
                case 2 -> searchByComponentType(components, sc);
                case 3 -> searchByReleaseYear(components, sc);
                case 4 -> searchByPrice(components, sc);
                case 5 -> exportTopN(components, sc);
                case 6 -> saveAllComponents(components);
                case 7 -> exportPriceStats(components);
                case 0 -> System.out.println("Exiting program...");
                default -> System.out.println("Please choose an option between 0 and 7");
            }
            System.out.println();
        } while (choice != 0);
    }

    // UI Helpers (for all of the menu options)

    // this asks the user for a CSV path, by pressing enter it will use the default path
    private static String promptforCSVPath(Scanner sc) {
        System.out.println("Enter a path to export the CSV to (press enter for the default path)");
        System.out.println("Default -> " + DEFAULT_PATH);
        System.out.print("<> > ");
        String input = sc.nextLine().trim();
        return input.isEmpty() ? DEFAULT_PATH : input;
    }

    private static void printBanner(String Path, int count) {
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        String line = "=".repeat(64);
        System.out.println(line);
        System.out.println(" Computer Store Component Inventory ");
        System.out.println(" Data file: " + Path);
        System.out.println(" Loaded: " + count + " rows      Run: " + ts);
        System.out.println(line);
        System.out.println();
    }

    private static void printMenu() {
        System.out.println("=============================================");
        System.out.println("Computer Hardware Store");
        System.out.println("=============================================");
        System.out.println("(1) List all Computer Components");
        System.out.println("(2) Search by Component Type");
        System.out.println("(3) Search By Release Year");
        System.out.println("(4) Search by Price");
        System.out.println("(5) Export Most Expensive");
        System.out.println("(6) Export All Components");
        System.out.println("(7) Export Price Stats");
        System.out.println("(0) Exit");
        System.out.println("=============================================");
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number")

            }
        }
    }

    private static ArrayList<Components> loadComponents(String path) {
        ArrayList<Components> list = new ArrayList<>();
        File f = new File(path);
        if (!f.exists()) {
            System.out.println("Could not find file: " + path);
            return list;
        }
        try (Scanner file = new Scanner(f, "UTF-8")) {
            boolean firstLine = true;
            while (file.hasNextLine()) {
                String line = file.nextLine();
                if (line.trim().isEmpty()) continue;

                if (firstLine && looksLikeHeader (line)) {
                    firstLine = false;
                    continue;
                }
                firstLine = false;
                continue;
            }
            firstLine = false;


            String[] p = line.split(",", -1);
            if (p/)
        }
    }



}