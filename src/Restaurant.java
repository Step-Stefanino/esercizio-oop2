package esercizio.src;

public class Restaurant {
    public String name;
    public MenuItem[] menu;

    public Restaurant(String name, MenuItem[] menu){
        this.name = name;
        this.menu = menu;
    }

    public void stampaMenu(){
        System.out.println("Menu del ristorante: " + name);
        for(MenuItem item : menu){
            item.stampaInfo();
        }
    }
}