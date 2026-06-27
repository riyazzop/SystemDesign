package Observer;

public class YoutubeSubscriber implements Subscriber{
    private String name;
    public YoutubeSubscriber(String name){
        this.name=name;
    }
    @Override
    public void notify(String video){
        System.out.println("Youtube push notification to user "+this.name+" for video "+video);
    }
}

