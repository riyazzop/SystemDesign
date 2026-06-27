package StateDesignPattern;

public class GreenState implements TrafficLightState{
    public void next(TrafficLightContext context){
        System.out.println("Switching from Green to Yellow");
        context.setState(new YellowState());
    }
    public String getColor(){
        return "Green";
    }
}
