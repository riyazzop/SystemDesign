package StateDesignPattern;

public class RedState implements TrafficLightState{
    public void next(TrafficLightContext context){
        System.out.println("Switching from Red to Green state");
        context.setState(new GreenState());
    }
    public String  getColor(){
        return "Red";
    }
}
