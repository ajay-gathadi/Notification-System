package strategyAlgorithm;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TrendingContentStrategy implements RecommendationStrategy{
    private Map<String, Integer> trendingScores;

    public TrendingContentStrategy(Map<String, Integer> trendingScores) {
        this.trendingScores = trendingScores;
        intializeTrendingData();
    }

    private void intializeTrendingData() {
        trendingScores.put("viral_dance_video", 10_000);
        trendingScores.put("breaking_news_post", 8_500);
        trendingScores.put("celebrity_announcement", 7_200);
        trendingScores.put("meme_compilation", 6_800);
        trendingScores.put("tutorial_cooking", 5_900);
    }

    @Override
    public List<String> recommend(String userId, List<String> userHistory, Map<String, Object> context) {
        System.out.println("Applying trending content strategy for user: " + userId);

        List<String> recommendations = new ArrayList<>();

        trendingScores.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(5)
                .forEach(entry -> recommendations.add(entry.getKey()));
        System.out.println("Trending recommendations: " + recommendations);
        return recommendations;
    }

    @Override
    public String getStrategyName() {
        return "TRENDING_CONTENT";
    }
}
