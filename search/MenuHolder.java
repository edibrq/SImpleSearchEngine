package search;

import java.util.*;

/**
 * Manages the search engine data, inverted index, and search operations.
 * Coordinates between user input and search strategies.
 */
public class MenuHolder {
    private ArrayList<String> data;
    private Map<String, List<Integer>> invertedIndex;
    private SearchStrategy strategy;
    private String currentStrategyName;

    /**
     * Initializes the inverted index from the dataset.
     * Maps each word (lowercase) to a list of line numbers where it appears.
     */
    private void initInvertIndex() {
        invertedIndex = new HashMap<>();
        int lineCount = 0;
        for (String str : data) {
            String[] words = str.split(" ");
            for (String word : words) {
                if (!invertedIndex.containsKey(word.toLowerCase(Locale.ROOT))) {
                    List<Integer> list = new ArrayList<>();
                    list.add(lineCount);
                    invertedIndex.put(word.toLowerCase(Locale.ROOT), list);
                } else {
                    invertedIndex.get(word.toLowerCase(Locale.ROOT)).add(lineCount);
                }
            }
            lineCount++;
        }
    }

    /**
     * Displays the main menu options to the user.
     */
    public static void showMenu() {
        System.out.println("=== Menu ===");
        System.out.println("1. Find a person");
        System.out.println("2. Print all people");
        System.out.println("0. Exit");
    }

    private ArrayList<String> search(String query) {
        ArrayList<String> searchResult = new ArrayList<>();
        if (invertedIndex.containsKey(query)) {
            List<Integer> lines = invertedIndex.get(query);
            for (int index : lines) {
                searchResult.add(data.get(index));
            }
        }
        return searchResult;
    }

    /**
     * Prints all people in the dataset to the console.
     */
    public void printAllPeople() {
        System.out.println("=== List of people ===");
        data.stream().forEach(System.out::println);
        System.out.println();
    }

    /**
     * Interactive method to find people using the current search strategy.
     * Prompts user for search query and displays matching results.
     */
    public void findPerson() {
        if (strategy == null) {
            System.out.println("Error: No search strategy selected!");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a name or email to search all suitable people.");
        String query = scanner.nextLine();

        System.out.println("\nSearching with strategy: " + currentStrategyName);
        List<String> searchResult = strategy.search(query, invertedIndex, data);

        if (!searchResult.isEmpty()) {
            System.out.println("Found " + searchResult.size() + " matching result(s):\n");
            for (String result : searchResult) {
                System.out.println(result);
            }
        } else {
            System.out.println("No matching people found.");
        }
        System.out.println();
    }

    /**
     * Constructs a MenuHolder with the given dataset.
     * Initializes the inverted index and sets default ANY strategy.
     *
     * @param data The dataset of person records
     */
    public MenuHolder(ArrayList<String> data) {
        this.data = data;
        initInvertIndex();
        // Set default strategy to ANY
        this.strategy = new AnySearchStrategy();
        this.currentStrategyName = "ANY (default)";
    }

    /**
     * Sets the current search strategy.
     *
     * @param strategy The search strategy to use
     */
    public void setStrategy(SearchStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Sets the current search strategy and its name.
     *
     * @param strategy The search strategy to use
     * @param strategyName The name of the strategy for display
     */
    public void setStrategy(SearchStrategy strategy, String strategyName) {
        this.strategy = strategy;
        this.currentStrategyName = strategyName;
    }

    /**
     * Gets the name of the current search strategy.
     *
     * @return The current strategy name
     */
    public String getCurrentStrategyName() {
        return currentStrategyName;
    }
}
