package esercizio.src;

public class App {
    public static void main(String[] args) throws Exception {
        Dish d1 = new Dish("panino con porchetta ", 9, "pane, porchetta , pepe");
        Dish d2 = new Dish("tagliere misto", 20, "prosciutto crudo, bresaola , speck , coppa, pecorino");

        Drink dr1 = new Drink("Aperol spritz", 6.5);
        Drink dr2 = new Drink("vino Bianco", 5);

        MenuItem[] menu = {d1,d2,dr1,dr2};

        Restaurant r = new Restaurant("wine and pork", menu);

        r.stampaMenu();


        
    }
}