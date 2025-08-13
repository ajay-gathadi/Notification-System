package notificationEvents;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class UserActivityStream implements Subject{
    private String userId;
    private String username;
    private List<Observer> observerList;
    private final ReentrantLock observerLock = new ReentrantLock();

    public UserActivityStream(String userId, String username) {
        this.userId = userId;
        this.username = username;
        this.observerList = new ArrayList<>();
    }

    @Override
    public void addObserver(Observer observer) {
        observerLock.lock();
        try{
            if(!observerList.contains(observer)){
                observerList.add(observer);
                System.out.println("notificationEvents.Observer " + observer.getObserverId() + " now following " + username);
            }
        } finally {
            observerLock.unlock();
        }
    }

    @Override
    public void removeObserver(Observer observer) {
        observerLock.lock();
        try{
            observerList.remove(observer);
            System.out.println("notificationEvents.Observer " + observer.getObserverId() + " has unfollowed " + username);
        } finally {
            observerLock.unlock();
        }
    }

    @Override
    public void notifyObservers(NotificationEvent event) {
        List<Observer> currentObservers;
        observerLock.lock();
        try{
            currentObservers = new ArrayList<>(observerList);
        } finally {
            observerLock.unlock();
        }

        for(Observer observer : currentObservers){
            try{
                observer.update(event);
                System.out.println("Notification sent to " + observer.getObserverId() + " for event: " + event.getEventType());
            } catch (Exception e){
                System.err.println("Failed to notify observer " + observer.getObserverId() + ": " + e.getMessage());
            }
        }
    }

    public void createPost(String content){
        System.out.println(username+" created a new post: " + content);
        NotificationEvent event = new NotificationEvent("POST_CREATED", userId, null, content);
        event.addMetaData("postType", "REGULAR");
        notifyObservers(event);
    }

    public void likePost(String targetUserId, String postId){
        System.out.println(username + " liked post");

        NotificationEvent event = new NotificationEvent("POST_LIKED", userId, targetUserId, postId);
        event.addMetaData("postId", postId);
        notifyObservers(event);
    }

    public void followUser(String targetUserID){
        System.out.println(username+" followed user with ID: " + targetUserID);
        NotificationEvent event = new NotificationEvent("USER_FOLLOWED", userId, targetUserID, null);
        notifyObservers(event);
    }

}
