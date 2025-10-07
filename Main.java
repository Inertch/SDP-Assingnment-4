public class Main {
    public static void main(String[] args) {
        Container can = new Can();
        Drink soda = new Soda(can);
        System.out.println(soda.serve());
        Container mug = new Mug();
        Drink coffee = new Soda(mug);
        System.out.println(coffee.serve());
        Container wineBottle = new wineBottle();
        Drink wine = new Wine(wineBottle);
        System.out.println(wine.serve());
        Container bottle = new plasticBottle();
        Drink soda2 = new Soda(bottle);
        System.out.println(soda2.serve());
    }
}