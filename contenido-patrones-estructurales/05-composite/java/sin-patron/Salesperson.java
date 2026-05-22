public class Salesperson {

    private String name;
    private double totalExpenses;

    public Salesperson(String name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    public void payExpenses(double amount) {
        totalExpenses += amount;
        System.out.println("Pagando $" + amount + " en gastos al vendedor " + name);
    }

    public double getTotalExpenses() {
        return totalExpenses;
    }

    public String getName() {
        return name;
    }
}
