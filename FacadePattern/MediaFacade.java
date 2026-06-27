package FacadePattern;

public class MediaFacade {
    private MusicPlayer musicPlayer;
    private VideoPlayer videoPlayer;
    private ImageViewer imageViewer;
    public MediaFacade(){
        this.musicPlayer=new MusicPlayer();
        this.videoPlayer=new VideoPlayer();
        this.imageViewer=new ImageViewer();
    }
    public void performAction(String action){
        switch (action.toLowerCase()) {
            case "playmusic":
                musicPlayer.initializeAudioDriers();
                musicPlayer.decodeAudio();
                musicPlayer.startPlayback();
                break;
            case "videoplayer":
                videoPlayer.setupRenderingEngine();
                videoPlayer.loadVideofile();
                videoPlayer.playVideo();
                break;
            case "imageview":
                imageViewer.loadImagefile();
                imageViewer.applyScaling();
                imageViewer.diplayImage();
                break;
            default:
                System.out.println("Invalid operation");
                break;
        }
    }
}
