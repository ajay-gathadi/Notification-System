package notificationHandler;

import notificationEvents.NotificationEvent;
import notificationEvents.Observer;

public class NotificationHandler implements Observer {
    private String handlerId;
    private String handlerType;
    private boolean isEnabled;

    public NotificationHandler(String handlerId, String handlerType) {
        this.handlerId = handlerId;
        this.handlerType = handlerType;
        this.isEnabled = true;
    }

    @Override
    public void update(NotificationEvent event) {
        if(!isEnabled) return;

        switch (handlerType){
            case "PUSH":
                handlePushNotification(event);
                break;

            case "EMAIL":
                handleEmailNotification(event);
                break;

            case "IN_APP":
                handleInAppNotification(event);
                break;

            case "SMS":
                handleSMSNotification(event);
                break;

            default:
                System.err.println("Unknown handler type: " + handlerType);
        }
    }

    private void handleSMSNotification(NotificationEvent event) {
        System.out.println(" SMS: "+ formatNotificationMessage(event));
    }

    private void handleInAppNotification(NotificationEvent event) {
        System.out.println("🔔 IN_APP: "+ formatNotificationMessage(event));
    }

    private void handleEmailNotification(NotificationEvent event) {
        System.out.println("?? EMAIL: "+ formatNotificationMessage(event));
    }

    private void handlePushNotification(NotificationEvent event) {
        System.out.println("📱 PUSH: "+ formatNotificationMessage(event));
    }

    private String formatNotificationMessage(NotificationEvent event) {
        return String.format("[%s] %s from user %s", event.getEventType(), event.getContent(), event.getSourceUserId());
    }

    @Override
    public String getObserverId() {
        return handlerId;
    }

    public void setEnabled(boolean enabled) {
        isEnabled = enabled;
        System.out.println(handlerType + " notification " + (enabled ? "enabled" : "disabled") + " for handler: " + handlerId);
    }
}
