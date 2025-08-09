public class NotificationHandler implements Observer{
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

        }
    }

    @Override
    public String getObserverId() {
        return "";
    }
}
