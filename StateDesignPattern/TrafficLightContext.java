package StateDesignPattern;

public class TrafficLightContext {
    TrafficLightState curState;
    public TrafficLightContext(){
        curState=new RedState();
    }
    public void setState(TrafficLightState state){
        this.curState=state;
    }
    public void next(){
        curState.next(this);
    }
    public String getColor(){
        return curState.getColor();
    }
}
