package notificationEvents;

import java.util.HashMap;
import java.util.Map;

public class NotificationEvent {
    private final String eventType;
    private final String sourceUserId;
    private final String targetUserId;
    private final String content;
    private final Long timestamp;
    private final Map<String, Object> metadata;

    public NotificationEvent(String eventType, String sourceUserId, String targetUserId, String content) {
        this.eventType = eventType;
        this.sourceUserId = sourceUserId;
        this.targetUserId = targetUserId;
        this.content = content;
        this.timestamp = System.currentTimeMillis();
        this.metadata = new HashMap<>();
    }

    public String getEventType() {
        return eventType;
    }

    public String getSourceUserId() {
        return sourceUserId;
    }

    public String getTargetUserId() {
        return targetUserId;
    }

    public String getContent() {
        return content;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void addMetaData(String key, Object value) {
        if (metadata != null) {
            metadata.put(key, value);
        }
    }

    public Object getMetaData(String key) {
        if (metadata != null) {
            return metadata.get(key);
        }
        return null;
    }
}
