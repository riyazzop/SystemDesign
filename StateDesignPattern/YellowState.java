package StateDesignPattern;

public class YellowState implements TrafficLightState{
    public void next(TrafficLightContext context){
        System.out.println("Switching from Yellow to Red");
        context.setState(new RedState());
    }
    public String getColor(){
        return "Yellow";
    }
}
