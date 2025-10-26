package search;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Abstract base class for search strategies.
 * Implements the Strategy design pattern for different search algorithms.
 */
public abstract class SearchStrategy {
    /**
     * Searches for records matching the query using the inverted index.
     *
     * @param query The search query string
     * @param invertIndex Map of words to line numbers where they appear
     * @param data The complete dataset of records
     * @return List of matching records
     */
    abstract List<String> search(String query, Map<String, List<Integer>> invertIndex, List<String> data);
}
