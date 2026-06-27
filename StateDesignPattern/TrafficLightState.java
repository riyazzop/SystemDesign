package StateDesignPattern;

public interface TrafficLightState {
    String getColor();
    void next(TrafficLightContext context);
}
