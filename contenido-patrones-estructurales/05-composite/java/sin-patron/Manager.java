public class Manager {

    private String name;
    private double totalExpenses;

    public Manager(String name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    public void payExpenses(double amount) {
        totalExpenses += amount;
        System.out.println("Pagando $" + amount + " en gastos al gerente " + name);
    }

    public double getTotalExpenses() {
        return totalExpenses;
    }

    public String getName() {
        return name;
    }
}
