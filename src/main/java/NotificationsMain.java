import notificationEvents.Observer;
import notificationEvents.UserActivityStream;
import notificationHandler.NotificationHandler;
import processors.MediaProcessor;
import processors.MediaProcessorFactory;
import strategyAlgorithm.ContentRecommendationEngine;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NotificationsMain {
    public static void main(String[] args) {
        System.out.println(" ===== Notification System =====");

        System.out.println("\n----- OBSERVER PATTERN : Real-time Notification System -----");
        demonstrateObserverPattern();

        System.out.println("\n----- FACTORY PATTERN : Dynamic Media Processing -----");
        demonstrateFactoryPattern();

        System.out.println("\n----- STRATEGY PATTERN : Flexible Recommendation Engine -----");
        demonstrateStrategyPattern();

        System.out.println("\n----- PATTERNS INTEGRATION : Complete Social Media System -----");
        demonstratePatternsIntegration();
    }

    private static void demonstratePatternsIntegration() {
        System.out.println("\n----- PATTERNS INTEGRATION : Complete Social Media System -----");
        System.out.println("Creating integrated social media system...");

        UserActivityStream user = new UserActivityStream("creator001", "content_creator");
        NotificationHandler notificationHandler = new NotificationHandler("system_001", "IN_APP");
        user.addObserver(notificationHandler);

        ContentRecommendationEngine recommendationEngine = new ContentRecommendationEngine();

        Map<String, Object> videoMetadata = createVideoMetaData(120, 24);
        MediaProcessor videoProcessor = MediaProcessorFactory.createMediaProcessor("new_content.mp4", 80000000, videoMetadata);

        System.out.println("\n===== Complete Workflow =====");

        videoProcessor.process();
        user.createPost("Just uploaded an amazing new video!");

        Map<String, Object> context = new HashMap<>();
        context.put("isNewUser", false);
        context.put("userEngagement", 75);

        List<String> recommendations = recommendationEngine.getContextualRecommendations("viewer001", Arrays.asList("previous_video", "liked_post"), context);

        System.out.println("----------------------------------------------------------------");
        System.out.println("SYSTEM INTEGRATION COMPLETE - ALL PATTERNS WORKING TOGETHER! :)!");
    }

    private static void demonstrateStrategyPattern() {
        ContentRecommendationEngine engine = new ContentRecommendationEngine();

        String userId = "user123";
        List<String> userHistory = Arrays.asList("watched_tutorial", "liked_tech_post");
        Map<String, Object> context = new HashMap<>();

        System.out.println("===== Manual Strategy =====");

        engine.setStrategy("TRENDING");
        engine.getRecommendations(userId, userHistory, context);

        engine.setStrategy("PERSONALIZED");
        engine.getRecommendations(userId, userHistory, context);

        engine.setStrategy("COLLABORATIVE");
        engine.getRecommendations(userId, userHistory, context);

        System.out.println("\n===== Contextual Strategy =====");

        context.put("isNewUser", true);
        context.put("timeOfDay", "morning");
        engine.getContextualRecommendations(userId, userHistory, context);

        context.put("isNewUser", false);
        context.put("userEngagement", 90);
        engine.getContextualRecommendations(userId, userHistory, context);

        context.put("userEngagement", 30);
        engine.getContextualRecommendations(userId, userHistory, context);

    }

    private static void demonstrateFactoryPattern() {
        List<MediaFile> mediaFiles = Arrays.asList(
                new MediaFile("vacation_photo.jpg", 2500000, createImageMetaData(1920, 1080)),
                new MediaFile("tutorial_video.mp4", 150000000, createVideoMetaData(300, 30)),
                new MediaFile("podcast_episode.mp3", 45000000, createAudioMetaData(1800, 320)),
                new MediaFile("profile_pic.png", 100000000, createVideoMetaData(512, 512))
        );

        for(MediaFile file : mediaFiles){
            try{
                MediaProcessor processor = MediaProcessorFactory.createMediaProcessor(file.fileName, file.fileSize, file.metadata);
                processor.process();
                processor.compress(75);
                processor.generateThumbnail();
                System.out.println("Processed media file: " + file.fileName);
            } catch (IllegalArgumentException e){
                System.out.println("Unsupported media type: " + file.fileName);
            }
        }
    }

    public static void demonstrateObserverPattern() {
        UserActivityStream influencer = new UserActivityStream("user123", "tech_influencer");

        NotificationHandler pushHandler = new NotificationHandler("push_001", "PUSH");
        NotificationHandler emailHandler = new NotificationHandler("email_001", "EMAIL");
        NotificationHandler inAppHandler = new NotificationHandler("in_app_001", "IN_APP");

        influencer.addObserver((Observer) pushHandler);
        influencer.addObserver((Observer) emailHandler);
        influencer.addObserver((Observer) inAppHandler);

        influencer.createPost("Just published my new tutorial on microservices!");
        influencer.likePost("user456","post789");
        influencer.followUser("user789");

        emailHandler.setEnabled(false);
        influencer.createPost("This notification won't go to the EMAIL");

        influencer.removeObserver((Observer) pushHandler);
        influencer.createPost("PUSH notification unsubscribed");
    }

    private static Map<String, Object> createImageMetaData(int width, int height){
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("width", width);
        metadata.put("height", height);
        return metadata;
    }

    private static Map<String, Object> createVideoMetaData(int duration, int frameRate){
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("duration", duration);
        metadata.put("frameRate", frameRate);
        return metadata;
    }

    private static Map<String, Object> createAudioMetaData(int duration, int bitRate){
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("duration", duration);
        metadata.put("bitRate", bitRate);
        return metadata;
    }

    static class MediaFile {
        String fileName;
        long fileSize;
        Map<String, Object> metadata;

        MediaFile(String fileName, long fileSize, Map<String, Object> metadata) {
            this.fileName = fileName;
            this.fileSize = fileSize;
            this.metadata = metadata;
        }
    }
}
