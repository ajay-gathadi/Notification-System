package strategyAlgorithm;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ContentRecommendationEngine {
    private RecommendationStrategy currentStrategy;
    private Map<String, RecommendationStrategy> availableStrategies;

    public ContentRecommendationEngine(){
        this.availableStrategies = new HashMap<>();

        availableStrategies.put("TRENDING", new TrendingContentStrategy());
        availableStrategies.put("PERSONALIZED", new PersonalizedContentStrategy());
        availableStrategies.put("COLLABORATIVE", new CollaborativeFilteringStrategy());

        this.currentStrategy = availableStrategies.get("PERSONALIZED");
    }

    public void setStrategy(String strategyName){
        RecommendationStrategy strategy = availableStrategies.get(strategyName);

        if(strategy != null){
            this.currentStrategy = strategy;
            System.out.println("Switched to " + strategy.getStrategyName() + " strategy.");
        } else {
            System.out.println("Unknown strategy: " + strategyName);
        }
    }

    public List<String> getRecommendations(String userId, List<String> userHistory, Map<String, Object> context) {
        System.out.println("Getting recommendations using " + currentStrategy.getStrategyName() + " strategy.");
        return currentStrategy.recommend(userId, userHistory, context);
    }

    public List<String> getContextualRecommendations(String userId, List<String> userHistory, Map<String, Object> context) {
        String timeOfDay = (String) context.getOrDefault("timeOfDay", "afternoon");
        boolean isNewUser = (Boolean) context.getOrDefault("isNewUser", false);
        int userEngagement = (Integer) context.getOrDefault("userEngagement", 50);

        if(isNewUser){
            setStrategy("TRENDING");
        } else if(userEngagement > 80){
            setStrategy("PERSONALIZED");
        } else {
            setStrategy("COLLABORATIVE");
        }
        return currentStrategy.recommend(userId, userHistory, context);
    }

    public String getCurrentStrategyName() {
        return currentStrategy.getStrategyName();
    }
}
