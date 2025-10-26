package search;

import java.util.*;

/**
 * Search strategy that finds records containing ALL words in the query.
 * Uses set intersection to find lines where all query words appear.
 */
public class AllSearchStrategy extends SearchStrategy {
    /**
     * Searches for records containing ALL words in the query.
     * Returns only records that contain every single word from the query.
     *
     * @param query The search query string (space-separated words)
     * @param invertIndex Map of words to line numbers where they appear
     * @param data The complete dataset of records
     * @return List of records containing all query words
     */
    @Override
    List<String> search(String query, Map<String, List<Integer>> invertIndex, List<String> data) {
        ArrayList<String> result = new ArrayList<>();
        String[] words = query.split(" ");

        if (words.length == 0) {
            return result;
        }

        // Start with lines containing the first word
        Set<Integer> candidateLines = new HashSet<>();
        String firstWord = words[0].toLowerCase(Locale.ROOT);
        if (invertIndex.containsKey(firstWord)) {
            candidateLines.addAll(invertIndex.get(firstWord));
        } else {
            return result; // First word not found, no results possible
        }

        // Intersect with lines containing each subsequent word
        for (int i = 1; i < words.length; i++) {
            String word = words[i].toLowerCase(Locale.ROOT);
            if (invertIndex.containsKey(word)) {
                candidateLines.retainAll(invertIndex.get(word));
            } else {
                return result; // Word not found, no results possible
            }
        }

        // Collect the actual data lines
        for (Integer index : candidateLines) {
            result.add(data.get(index));
        }

        return result;
    }
}
