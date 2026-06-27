package Observer;

public class Main {
    public static void main(String[] args) {
        YoutubeChannelImpl channel=new YoutubeChannelImpl();
        Subscriber sub1=new YoutubeSubscriber("Riyaz");
        Subscriber sub2=new EmailSubscriber("[EMAIL_ADDRESS]");
        
        channel.addSubscriber(sub1);
        channel.addSubscriber(sub2);
        channel.uploadVideo("Riyaz uploaded a new video");
        channel.removeSubscriber(sub1);
        channel.uploadVideo("Riyaz uploaded another new video");
    }
}
