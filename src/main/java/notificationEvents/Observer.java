package notificationEvents;

public interface Observer {
    void update(NotificationEvent event);
    String getObserverId();
}
