package FacadePattern;

public class VideoPlayer {
    public void setupRenderingEngine(){
        System.out.println("Rendering engine started");
    }
    public void loadVideofile(){
        System.out.println("Video file loaded");
    }
    public void playVideo(){
        System.out.println("Video started playing");
    }
}
