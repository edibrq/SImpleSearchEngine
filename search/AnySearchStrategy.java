package search;

import java.util.*;

/**
 * Search strategy that finds records containing ANY word in the query.
 * Uses set union to find all lines where at least one query word appears.
 */
public class AnySearchStrategy extends SearchStrategy {
    /**
     * Searches for records containing ANY word in the query.
     * Returns records that contain at least one word from the query.
     *
     * @param query The search query string (space-separated words)
     * @param invertIndex Map of words to line numbers where they appear
     * @param data The complete dataset of records
     * @return List of records containing any query word (no duplicates)
     */
    @Override
    List<String> search(String query, Map<String, List<Integer>> invertIndex, List<String> data) {
        Set<Integer> matchedIndices = new HashSet<>();

        for (String word : Arrays.asList(query.split(" "))) {
            String lowerWord = word.toLowerCase(Locale.ROOT);
            if (invertIndex.containsKey(lowerWord)) {
                matchedIndices.addAll(invertIndex.get(lowerWord));
            }
        }

        List<String> result = new ArrayList<>();
        for (Integer index : matchedIndices) {
            result.add(data.get(index));
        }
        return result;
    }
}
