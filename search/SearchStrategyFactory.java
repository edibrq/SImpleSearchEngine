package search;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Factory class for creating SearchStrategy instances.
 * Implements the Factory design pattern.
 */
public class SearchStrategyFactory {
    /** Constant for ALL search strategy */
    public static final String STRATEGY_ALL = "ALL";
    /** Constant for ANY search strategy */
    public static final String STRATEGY_ANY = "ANY";
    /** Constant for NONE search strategy */
    public static final String STRATEGY_NONE = "NONE";

    private SearchStrategyFactory() { }

    /**
     * Creates a SearchStrategy based on the strategy name.
     * The name is case-insensitive.
     *
     * @param query The strategy name (ALL, ANY, or NONE)
     * @return A SearchStrategy implementation, or empty strategy if unknown
     */
    public static SearchStrategy buildStrategy(String query) {
        switch (query.toUpperCase()) {
            case STRATEGY_ALL:
                return new AllSearchStrategy();
            case STRATEGY_ANY:
                return new AnySearchStrategy();
            case STRATEGY_NONE:
                return new NoneSearchStrategy();
            default:
                return new SearchStrategy() {
                    @Override
                    List<String> search(String query, Map<String, List<Integer>> invertedIndex, List<String> data) {
                        return new ArrayList<>();
                    }
                };
        }
    }
}
