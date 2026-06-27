package Decoratorr;

public abstract class CoffeeDecorator implements Coffee{
    protected Coffee coffee;
    public CoffeeDecorator(Coffee coffee){
        this.coffee=coffee;
    }
    public String getDescription(){
        return this.coffee.getDescription();
    }
    public double getCost(){
        return this.coffee.getCost();
    }
    
}
