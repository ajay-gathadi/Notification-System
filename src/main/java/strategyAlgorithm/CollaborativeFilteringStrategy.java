package strategyAlgorithm;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class CollaborativeFilteringStrategy implements RecommendationStrategy{
    private Map<String, List<String>> userSimilarities;

    public CollaborativeFilteringStrategy() {
        this.userSimilarities = new ConcurrentHashMap<>();
        intializeSimilarityData();
    }

    private void intializeSimilarityData() {
        userSimilarities.put("user123", List.of("user456", "user789"));
        userSimilarities.put("user456", List.of("user123", "user101"));
        userSimilarities.put("user789", List.of("user123", "user202"));
    }

    @Override
    public List<String> recommend(String userId, List<String> userHistory, Map<String, Object> context) {
        System.out.println("Applying Collaborative filtering strategy for user: " + userId);

        List<String> similarUsers = userSimilarities.getOrDefault(userId, new ArrayList<>());
        List<String> recommendations = new ArrayList<>();

        for(String similarUser : similarUsers){
            recommendations.addAll(getPopularContentForUser(similarUser));
        }

        recommendations = recommendations.stream()
                .filter(content -> !userHistory.contains(content))
                .distinct()
                .limit(5)
                .collect(Collectors.toList());

        System.out.println("Collaborative filtering recommendations: " + recommendations);
        return recommendations;
    }

    private Collection<String> getPopularContentForUser(String userId) {
        return Arrays.asList("recommended_post_" + userId + "shared_interest_content");
    }

    @Override
    public String getStrategyName() {
        return "COLLABORATIVE_FILTERING";
    }
}
