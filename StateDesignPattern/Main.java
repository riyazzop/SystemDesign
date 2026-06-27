package StateDesignPattern;

public class Main {
    public static void main(String[] args) {
        TrafficLightContext trafficLight=new TrafficLightContext();
        for (int i = 0; i <10; i++) {
            trafficLight.next();
            
        }

    }
}
