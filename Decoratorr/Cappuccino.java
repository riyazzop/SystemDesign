package Decoratorr;

public class Cappuccino implements Coffee{
    public String getDescription(){
        return "Cappuccino coffee";
    }
    public double getCost(){
        return 3.0;
    }
}
