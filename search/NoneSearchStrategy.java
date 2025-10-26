package search;

import java.util.*;

/**
 * Search strategy that finds records containing NONE of the words in the query.
 * Returns all records that don't contain any of the query words.
 */
public class NoneSearchStrategy extends SearchStrategy {
    /**
     * Searches for records containing NONE of the words in the query.
     * Returns records that don't contain any word from the query.
     *
     * @param query The search query string (space-separated words)
     * @param invertIndex Map of words to line numbers where they appear
     * @param data The complete dataset of records
     * @return List of records containing none of the query words
     */
    @Override
    List<String> search(String query, Map<String, List<Integer>> invertIndex, List<String> data) {
        Set<Integer> indexSet = new HashSet<>();
        List<String> result = new ArrayList<>();

        for (String word : Arrays.asList(query.split(" "))) {
            String lowerWord = word.toLowerCase(Locale.ROOT);
            if (invertIndex.containsKey(lowerWord)) {
                indexSet.addAll(invertIndex.get(lowerWord));
            }
        }
        for (int i = 0; i < data.size(); i++) {
           if (!indexSet.contains(i)) {
                result.add(data.get(i));
           }
        }
        return result;
    }
}
