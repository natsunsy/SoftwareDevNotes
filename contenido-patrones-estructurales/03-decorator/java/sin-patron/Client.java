public class Client {

    public static void main(String[] args) {
        Beverage espresso = new Espresso();
        System.out.println(espresso.getDescription() + " : $" + espresso.getCost());

        Beverage espressoWithMilk = new EspressoWithMilk();
        System.out.println(espressoWithMilk.getDescription() + " : $" + espressoWithMilk.getCost());

        Beverage houseBlendWithMilk = new HouseBlendWithMilk();
        System.out.println(houseBlendWithMilk.getDescription() + " : $" + houseBlendWithMilk.getCost());

        Beverage espressoWithMilkAndMocha = new EspressoWithMilkAndMocha();
        System.out.println(espressoWithMilkAndMocha.getDescription() + " : $" + espressoWithMilkAndMocha.getCost());

        // ¿Qué pasa si el cliente quiere Espresso + Milk + Mocha + WhippedCream?
        // Necesitaríamos crear: EspressoWithMilkAndMochaAndWhippedCream.java
        // Y así para CADA combinación posible...
    }
}
