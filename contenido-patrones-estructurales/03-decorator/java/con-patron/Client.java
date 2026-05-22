public class Client {

    public static void main(String[] args) {
        // Espresso simple
        Beverage espresso = new Espresso();
        printOrder(espresso);

        // Espresso con leche
        Beverage espressoWithMilk = new Milk(new Espresso());
        printOrder(espressoWithMilk);

        // House Blend con Mocha y crema batida
        Beverage houseBlendDeluxe = new WhippedCream(new Mocha(new HouseBlend()));
        printOrder(houseBlendDeluxe);

        // Espresso con todos los condimentos
        Beverage ultimateEspresso = new Caramel(
            new WhippedCream(
                new Mocha(
                    new Milk(new Espresso())
                )
            )
        );
        printOrder(ultimateEspresso);
    }

    private static void printOrder(Beverage beverage) {
        System.out.printf("%s : $%.2f%n",
            beverage.getDescription(),
            beverage.getCost());
    }
}
