package processors;

import java.util.Map;

public class MediaProcessorFactory {
    public static MediaProcessor createMediaProcessor(String fileName, long fileSize, Map<String, Object> metadata){
        String extension = getFileExtension(fileName).toLowerCase();

        switch (extension) {
            case "jpg":
            case "jpeg":
            case "png":
            case "gif":
                return createImageProcessor(fileName, fileSize, metadata);

            case "mp4":
            case "avi":
            case "mov":
            case "webcam":
                return createVideoProcessor(fileName, fileSize, metadata);

            case "mp3":
            case "wav":
            case "aac":
            case "flac":
                return createAudioProcessor(fileName, fileSize, metadata);

            default:
                throw new IllegalArgumentException("Unsupported media type: " + extension);
        }
    }

    private static MediaProcessor createAudioProcessor(String fileName, long fileSize, Map<String, Object> metadata) {
        int duration = (Integer) metadata.getOrDefault("duration", 180);
        int bitRate = (Integer) metadata.getOrDefault("bitRate", 320);

        return new AudioProcessor(fileName, fileSize, duration, bitRate);
    }

    private static MediaProcessor createVideoProcessor(String fileName, long fileSize, Map<String, Object> metadata) {
        int duration = (Integer) metadata.getOrDefault("duration", 60);
        int frameRate = (Integer) metadata.getOrDefault("frameRate", 30);

        return new VideoProcessor(fileName, fileSize, duration, frameRate);
    }

    private static MediaProcessor createImageProcessor(String fileName, long fileSize, Map<String, Object> metadata) {
        int width = (Integer) metadata.getOrDefault("width", 1920);
        int height = (Integer) metadata.getOrDefault("height", 1080);

        return new ImageProcessor(fileName, fileSize, width, height);
    }

    private static String getFileExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex == -1) {
            return "";
        }

        return fileName.substring(lastDotIndex + 1);
    }
}
