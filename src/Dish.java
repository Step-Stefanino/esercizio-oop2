package esercizio.src;
public class Dish extends MenuItem{

    public String ingredient;

    public Dish(String name, double price, String ingredient) {
        super(name, price);
        this.ingredient = ingredient;
    }

    @Override
    public void stampaInfo() {
        System.out.println("Piatto: " + name + " " + price + "  euro " + "Ingredienti: " +  ingredient);
    }

}

