package Observer;

public class EmailSubscriber implements Subscriber {
    private String emailAddress;
    public EmailSubscriber(String emailAddress){
        this.emailAddress=emailAddress;
    }
    @Override
    public void notify(String video){
        System.out.println("Email notification to user for video :"+video+" at this emailaddress:"+this.emailAddress);
    }
}
