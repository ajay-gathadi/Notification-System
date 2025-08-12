package strategyAlgorithm;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class PersonalizedContentStrategy implements RecommendationStrategy {
    private Map<String, List<String>> userInterests;
    
    public PersonalizedContentStrategy(){
        this.userInterests = new ConcurrentHashMap<>();
        initializeUserProfiles();
    }

    private void initializeUserProfiles() {
        userInterests.put("user123", Arrays.asList("technology", "science", "programming"));
        userInterests.put("user456", Arrays.asList("fashion", "lifestyle", "travel"));
        userInterests.put("user789", Arrays.asList("sports", "fitness", "nutrition"));
    }

    @Override
    public List<String> recommend(String userId, List<String> userHistory, Map<String, Object> context) {
        System.out.println("Applying personalized content strategy for user: " + userId);

        List<String> userInterestTags = userInterests.getOrDefault(userId, Arrays.asList("general", "entertainment"));

        List<String> recommendations = new ArrayList<>();

        for(String interest : userInterestTags) {
            recommendations.addAll(getContentByInterest(interest));
        }

        recommendations = recommendations.stream()
                .distinct()
                .limit(5)
                .collect(Collectors.toList());

        System.out.println("Personalized recommendations: " + recommendations);
        return recommendations;
    }

    private Collection<String> getContentByInterest(String interest) {
        switch (interest){
            case "technology":
                return Arrays.asList("latest_tech_review", "ai_breakthrough_news");
            case "fashion":
                return Arrays.asList("summer_fashion_tips", "sustainable_clothing");
            case "sports":
                return Arrays.asList("workout_routine_video", "sports_highlights");
            default:
                return Arrays.asList("general_entertainment", "funny_cats_videos");
        }
    }

    @Override
    public String getStrategyName() {
        return "PERSONALIZED_CONTENT";
    }
}
