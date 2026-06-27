package Decoratorr;

public class Espresso implements Coffee{
    @Override
    public String getDescription(){
        return "Espresso coffee";
    }
    public double getCost(){
        return 2.0;
    }
}
