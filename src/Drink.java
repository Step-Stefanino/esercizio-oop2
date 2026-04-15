package esercizio.src;

public class Drink extends MenuItem{

    public Drink(String name, double price) {
        super(name, price);
    }

    @Override
    public void stampaInfo() {
        System.out.println("Drink: " + name + " " + price + " " + "euro");
    }

}