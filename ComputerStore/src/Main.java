import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Locale;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.FileNotFoundException;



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
        ArrayList<Components> components = loadComponents(CSVPath);

        // This prints the header, essentially the main thing you see before the data
        printBanner(CSVPath, components.size());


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
                case 5 -> exportTop(components, sc);
                case 6 -> exportByYear(components,sc);
                case 7 -> saveAllComponents(components);
                case 8 -> searchDetailedSpecsByID(components,sc);
                case 9 -> AddComponent(components, sc);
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

    // The banner that is used whenever the data is outputted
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

    // This is the main menuloop that is printed, shows all the options to the user
    private static void printMenu() {
        System.out.println("=============================================");
        System.out.println("Computer Hardware Store");
        System.out.println("=============================================");
        System.out.println("(1) List all Computer Components");
        System.out.println("(2) Search by Component Type");
        System.out.println("(3) Search By Release Year");
        System.out.println("(4) Search by Price");
        System.out.println("(5) Export Most Expensive");
        System.out.println("(6) Export by Release Year");
        System.out.println("(7) Export All Components");
        System.out.println("(8) Search Detailed Specs By ID");
        System.out.println("(9) Add Component");
        System.out.println("(0) Exit");
        System.out.println("=============================================");
    }

    // This reads the uder's input for the menu option they want
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");

            }
        }
    }

    private static boolean looksLikeHeader(String line) {
        String lower = line.toLowerCase(Locale.ROOT);
        return lower.startsWith("id,") || lower.contains("price");
    }

    private static double parseDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = sc.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            }
        }
    }

    // This is the module that loads the components from a file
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

                String[] p = line.split(",", -1);
                if (p.length != 7) continue;

                String id = p[0].trim();
                String name = p[1].trim();
                String type = p[2].trim();
                String priceStr = p[3].trim();
                String brand = p[4].trim();
                String release = p[5].trim();
                String stock = p[6].trim();
                if (name.isEmpty() || type.isEmpty()) continue;


                double price;
                try {
                    price = Double.parseDouble(priceStr);
                    if (price < 0) continue;
                } catch (NumberFormatException e) {
                    continue;
                }

                switch (type.toUpperCase()) {

                    case "GPU" -> list.add(new GPU(id, name, type, price, brand, release, stock,"","","",""));

                    default -> list.add(new Components(id,name,type,price,brand,release,stock));
                }

            }

        } catch (FileNotFoundException e) {
            System.out.println("Error when reading file: " + e.getMessage());
        }
        return list;
    }



    // Lists all components

    private static void listAllComponents(ArrayList<Components> components) {
        if (components.isEmpty()) {
            System.out.println("No data has been loaded");
            return;
        }
        System.out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                "id", "name", "type", "price", "brand", "release", "stock");
        System.out.println("-".repeat(90));

        for (Components c : components) {
            System.out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                    c.getID(), c.getName(), c.getComponentType(), c.getPrice(), c.getBrand(), c.getRelease(), c.getStock());
        }
        System.out.println("\n==============================\nTotal: " + components.size() + " Components" + "\n=================================");

    }

    // Searches by Component Type

    private static void searchByComponentType(ArrayList<Components> components, Scanner sc) {
        if (components.isEmpty()) {
            System.out.println("No data has been loaded");
            return;
        }
        System.out.println("=======================================");
        System.out.println("(1) CPU");
        System.out.println("(2) RAM");
        System.out.println("(3) Storage");
        System.out.println("(4) GPU");
        System.out.println("(5) PSU");
        System.out.println("=======================================");
        System.out.print("Enter a Number between 1-5 for Component Type <> > ");

        String type = sc.nextLine().trim();

        if (type.isEmpty()) {
            System.out.println("Error, you must enter a component type between 1-5");
            return;
        }

        String typeLower = type.toLowerCase(Locale.ROOT);

        String typeChosen = switch (typeLower) {
            case "1", "cpu" -> "cpu";
            case "2", "ram" -> "ram";
            case "3", "storage" -> "storage";
            case "4", "gpu" -> "gpu";
            case "5", "psu" -> "psu";
            default -> typeLower;
        };

        int count = 0;
        System.out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                "id", "name", "type", "price", "brand", "release", "stock");

        System.out.println("-".repeat(90));
        for (Components c : components) {
            if (!c.getComponentType().isBlank() &&
                c.getComponentType().toLowerCase(Locale.ROOT).equals(typeChosen)) {
                System.out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                        c.getID(), c.getName(), c.getComponentType(), c.getPrice(), c.getBrand(), c.getRelease(), c.getStock());
                count++;
            }
        }
        if (count == 0) {
            System.out.println("No Amount found for Component Type: " + type);
        } else {
            System.out.println("Results: " + count);
        }
    }

    // Search By Release Year

    private static void searchByReleaseYear(ArrayList<Components> components, Scanner sc) {
        if (components.isEmpty()) {
            System.out.println("No data has been loaded");
            return;
        }

        System.out.println("====================================================");
        System.out.println("(1) 2020-2026");
        System.out.println("(2) 2016-2019");
        System.out.println("(3) 2010-2015");
        System.out.println("(4) 2006-2009");
        System.out.println("(5) 2000-2005");
        System.out.println("(6) 1996-1999");
        System.out.println("(7) 1990-1995");
        System.out.println("====================================================");
        int choice = readInt(sc, "enter a number between 1-7 <> > ");


        int minYear;
        int maxYear;
        String years;

        switch (choice) {
            case 1 -> {
                minYear = 2020;
                maxYear = 2026;
                years = "2020-2026";
            }
            case 2 -> {
                minYear = 2016;
                maxYear = 2019;
                years = "2016-2019";
            }
            case 3 -> {
                minYear = 2010;
                maxYear = 2015;
                years = "2010-2015";
            }
            case 4 -> {
                minYear = 2006;
                maxYear = 2009;
                years = "2006-2009";
            }
            case 5 -> {
                minYear = 2000;
                maxYear = 2005;
                years = "2000-2005";
            }
            case 6 -> {
                minYear = 1996;
                maxYear = 1999;
                years = "1996-1999";
            }
            case 7 -> {
                minYear = 1990;
                maxYear = 1995;
                years = "1990-1995";
            }
            default -> {
                System.out.println("Error, you must select between 1-7 to search by year");
                return;
            }

        }

        int count = 0;
        System.out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                "id", "name", "type", "price", "brand", "release", "stock");

        System.out.println("-".repeat(90));

        for (Components c : components) {
            String releaseStr = c.getRelease();
            if (releaseStr == null || releaseStr.isBlank()) {
                continue;
            }

            int releaseYear;
            try {
                releaseYear = Integer.parseInt(releaseStr.trim());
            } catch (NumberFormatException e) {
                continue;
            }

            if (releaseYear >= minYear && releaseYear <= maxYear) {
                String type = (c.getComponentType() == null || c.getComponentType().isBlank())
                        ? "-" : c.getComponentType();
                System.out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                        c.getID(), c.getName(), c.getComponentType(),c.getPrice(),c.getBrand(),c.getRelease(),c.getStock());
                count++;
            }
        }


        if (count == 0) {
            System.out.println("Nothing was foud for that specific set of Years: " + choice);
        } else {
            System.out.println("Results: " + count);
        }

    }

    // Search By Price (Filters by least or most expensive)
    private static void searchByPrice(ArrayList<Components> components, Scanner sc) {
        if (components.isEmpty()) {
            System.out.println("No data has been loaded");
            return;
        }
        System.out.println("=======================================");
        System.out.println("(1) Filter Starting From Least Expensive");
        System.out.println("(2) Filter Starting From Most Expensive");
        System.out.println("=======================================");
        int choice = readInt(sc,"Enter a Number between 1-2 <> > ");

        if (choice != 1 && choice != 2) {
            System.out.println("You must select either 1 or 2");
            return;
        }

        ArrayList<Components> componentsFiltered = new ArrayList<>(components);

        if (choice == 1) {
            componentsFiltered.sort((highest, lowest) -> Double.compare(highest.getPrice(), lowest.getPrice()));

        } else {
            componentsFiltered.sort((highest, lowest) -> Double.compare(lowest.getPrice(), highest.getPrice()));
        }

        System.out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                "id", "name", "type", "price", "brand", "release", "stock");

        System.out.println("-".repeat(90));

        for (Components c : componentsFiltered) {
            String type = (c.getComponentType() == null || c.getComponentType().isBlank())
                    ? "-" : c.getComponentType();
            System.out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                    c.getID(), c.getName(), c.getComponentType(),c.getPrice(),c.getBrand(),c.getRelease(),c.getStock());
        }

        System.out.println("======================================");
        System.out.println("Filtering by price done");
        System.out.println("======================================");

    }

    // Export Most Expensive to least and outputs avg price of all Components
    private static void exportTop(ArrayList<Components> components, Scanner sc) {

        if (components.isEmpty()) {
            System.out.println("No data has been loaded");
            return;
        }
        Path finalPath = Paths.get(OUTPUT_PATH, "MostExpensiveComponents" + ".txt");
        ArrayList<Components> sortedComponents = new ArrayList<>(components);

        sortedComponents.sort((highest, lowest) -> Double.compare(lowest.getPrice(), highest.getPrice()));

        double totalAmount = 0.0;
        int count = 0;

        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(finalPath))) {

            out.println("============================================================");
            out.println("Most Expensive Components");
            out.println("============================================================");

            out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                    "Id", "name", "type", "price", "brand", "release", "stock");
            out.println("===========================================================");


            for (Components c: sortedComponents) {
                String type = (c.getComponentType() == null || c.getComponentType().isBlank())
                        ? "-" : c.getComponentType();
                out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                        c.getID(), c.getName(), c.getComponentType(), c.getPrice(), c.getBrand(),c.getRelease(),c.getStock());

                totalAmount += c.getPrice();
                count++;
            }

            double averagePrice = totalAmount / count;

            out.println("===================================================");
            out.printf("Total Value of all Components in the store: $.2f%n",totalAmount);
            out.printf("Average price of all Components",averagePrice);
            out.println("===================================================");

            System.out.print("Export Successful, saved to Path: " + finalPath);

        } catch (IOException e) {
            System.out.println("Error writing to path: " + e.getMessage());
        }


    }

    private static void exportByYear(ArrayList<Components> components, Scanner sc) {

        if (components.isEmpty()) {
            System.out.println("no data has been loaded.");
            return;
        }

        Path finalPath = Paths.get(OUTPUT_PATH, "ComponentsByYear" + ".txt");

        System.out.println("============================================");
        int minYear = readInt(sc,"Enter the minimum year you want to filter by <> > ");
        System.out.println("============================================");
        int maxYear = readInt(sc,"Enter the maximum year you want to filter by <> > ");
        System.out.println("============================================");

        int count = 0;

        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(finalPath))) {

            out.println("=====================================================");
            out.println("Components filtered from " + minYear + " To " + maxYear);
            out.println("=====================================================");

            out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                    "id", "name", "type", "price", "brand", "release", "stock");
            out.println("-".repeat(90));



            for (Components c : components) {
                String releaseStr = c.getRelease();
                if (releaseStr == null || releaseStr.isBlank()) {
                    continue;
                }

                int releaseYear;
                try {
                    releaseYear = Integer.parseInt(releaseStr.trim());
                } catch (NumberFormatException e) {
                    continue;
                }

                if (releaseYear >= minYear && releaseYear <= maxYear) {
                    String type = (c.getComponentType() == null || c.getComponentType().isBlank())
                            ? "-" : c.getComponentType();
                    out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                            c.getID(), c.getName(), c.getComponentType(),c.getPrice(),c.getBrand(),c.getRelease(),c.getStock());
                    count++;
                }
            }

            System.out.println("====================================================");
            System.out.println("Exported successfully to path: " + finalPath);
            System.out.println("====================================================");


        } catch (IOException e) {
            System.out.println("error writing to path: " + e.getMessage());
        }

    }
    // Save All Components into a CSV
    private static void saveAllComponents(ArrayList<Components> components) {

        if (components.isEmpty()) {
            System.out.println("no data has been loaded.");
            return;
        }

        Path finalPath = Paths.get(OUTPUT_PATH, "All Components" + ".txt");
        int count = 0;

        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(finalPath))) {

            out.println("==========================================================");
            out.println("All Computer Components in Computer Hardware Store");
            out.println("==========================================================");

            out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                    "id", "name", "type", "price", "brand", "release", "stock");
            out.println("-".repeat(90));

            for (Components c : components) {
                String type = (c.getComponentType() == null || c.getComponentType().isBlank())
                        ? "-" : c.getComponentType();
                out.printf("%-8s %-26s %-10s %-10s %-12s %-10s %-8s%n",
                        c.getID(), c.getName(), c.getComponentType(), c.getPrice(), c.getBrand(),c.getRelease(),c.getStock());

                count++;
            }

            out.println("========================================================");
            out.println("Total amount of " + count + " Components exported");

            System.out.println("================================================");
            System.out.print("Exported successfully to path: " + finalPath);

        } catch (IOException e) {
                System.out.println("error writing to path: " + e.getMessage());
            }
        }




    // Searches detailed specification of a Component by their ID (placeholder for now)
    private static void searchDetailedSpecsByID(ArrayList<Components> components, Scanner sc) {

        if (components.isEmpty()) {
            System.out.println("no data has been loaded.");
            return;
        }

        System.out.println("==========================================");
        System.out.print("Enter a Component ID: ");
        String componentID = sc.nextLine().trim();

        for (Components c : components) {

            if (c.getID().equalsIgnoreCase(componentID)) {

                c.readHardwareSpecs();
                c.DisplaySpecs();
                return;
            }
        }

        System.out.println("There is no Component with that ID: " + componentID);

    }

    // Adds Components (placeholder for now)
    private static void AddComponent(ArrayList<Components> components, Scanner sc) {
        if (components.isEmpty()) {
            System.out.println("no data has been loaded.");
            return;
        }

        System.out.println("============================================");
        System.out.print("Enter new component ID: ");
        String componentID = sc.nextLine().trim();
        System.out.print("enter new Component Name: ");
        String componentName = sc.nextLine().trim();

        System.out.println("============================================");
        System.out.println("Enter a Component Type from these options");
        System.out.println("============================================");
        System.out.println("(1) CPU");
        System.out.println("(2) GPU");
        System.out.println("(3) RAM");
        System.out.println("(4) Storage");
        System.out.println("(5) PSU");
        System.out.println("============================================");
        int componentChoice = readInt(sc, "Select Component Type <> > ");

        String componentType = switch (componentChoice) {
            case 1 -> "CPU";
            case 2 -> "GPU";
            case 3 -> "RAM";
            case 4 -> "Storage";
            case 5 -> "PSU";
            default -> "";
        };

        if (componentID.isEmpty() || componentName.isEmpty() || componentType.isEmpty()) {
            System.out.println("Error: You need to enter basic details");
            return;
        }

        double componentPrice = parseDouble(sc, "Enter Component Price: ");
        if (componentPrice < 0) {
            System.out.println("Price cannot be lower than 0");
            return;
        }

        System.out.print("Enter Component Brand: ");
        String componentBrand = sc.nextLine().trim();
        System.out.print("Enter Release Year: ");
        String componentRelease = sc.nextLine().trim();
        System.out.print("Enter Amount of Stock in Store: ");
        String componentStock = sc.nextLine().trim();

        components.add(new Components(componentID,componentName,componentType,componentPrice,componentBrand,componentRelease,componentStock));
        System.out.println("Added New Component " + componentName + " to Hardware Store");

    }






}