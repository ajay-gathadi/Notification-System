package strategyAlgorithm;

import java.util.List;
import java.util.Map;

public interface RecommendationStrategy {
    List<String> recommend(String userId, List<String> userHistory, Map<String, Object> context);
    String getStrategyName();
}
