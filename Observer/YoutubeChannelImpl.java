package Observer;

import java.util.ArrayList;
import java.util.List;

public class YoutubeChannelImpl implements YoutubeChannel{
    private List<Subscriber> subscribers=new ArrayList<>();
    private  String video;
    @Override
    public void addSubscriber(Subscriber subscriber){
        this.subscribers.add(subscriber);
        System.out.println("Subscriber added :"+subscriber.getClass().getSimpleName());
    }
    public void removeSubscriber(Subscriber subscriber){
        this.subscribers.remove(subscriber);
        System.out.println("Subscriber "+subscriber.getClass().getSimpleName()+" removed");
    }
    @Override
    public void notifySubscribers(){
        for (Subscriber subscriber : subscribers) {
            subscriber.notify(this.video);
        }
    }
    public void uploadVideo(String video){
        this.video=video;
        System.out.println("new video is uploaded :"+video);
        notifySubscribers();
    }
}
