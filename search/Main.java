package search;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

/**
 * Main entry point for the Simple Search Engine.
 * Provides an interactive menu for searching through a dataset of people.
 */
public class Main {
    /** Menu option: Find a person */
    private static final int MENU_FIND = 1;
    /** Menu option: Print all people */
    private static final int MENU_PRINT_ALL = 2;
    /** Menu option: Exit program */
    private static final int MENU_EXIT = 0;

    /**
     * Main method - loads data and presents interactive menu.
     *
     * @param args Command line arguments: --data <filename>
     */
    public static void main(String[] args) {
        ArrayList<String> dataset = new ArrayList<>();

        // Load data from file
        if (args.length >= 2 && args[0].equals("--data")) {
            File file = new File(args[1]);
            try (Scanner fileScanner = new Scanner(file)) {
                while (fileScanner.hasNextLine()) {
                    dataset.add(fileScanner.nextLine());
                }
            } catch (FileNotFoundException e) {
                System.out.println("Error: File not found - " + args[1]);
                return;
            }
        } else {
            System.out.println("Usage: java search.Main --data <filename>");
            return;
        }

        // Main menu loop
        try (Scanner scanner = new Scanner(System.in)) {
            MenuHolder holder = new MenuHolder(dataset);

            while (true) {
                MenuHolder.showMenu();

                try {
                    int option = Integer.parseInt(scanner.nextLine());

                    switch (option) {
                        case MENU_FIND:
                            System.out.println("Select a matching strategy: ALL, ANY, NONE");
                            String strategyName = scanner.nextLine();
                            holder.setStrategy(SearchStrategyFactory.buildStrategy(strategyName), strategyName.toUpperCase());
                            holder.findPerson();
                            break;
                        case MENU_PRINT_ALL:
                            holder.printAllPeople();
                            break;
                        case MENU_EXIT:
                            System.out.println("Bye!");
                            return;
                        default:
                            System.out.println("Incorrect option! Try again.");
                            break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter a number.");
                }
            }
        }
    }
}
