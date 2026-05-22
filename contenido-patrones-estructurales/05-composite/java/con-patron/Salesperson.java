public class Salesperson implements Employee {

    private String name;
    private double totalExpenses;

    public Salesperson(String name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    @Override
    public void payExpenses(double amount) {
        totalExpenses += amount;
        System.out.println("  [Salesperson] " + name + " recibe $" + amount);
    }

    @Override
    public double getTotalExpenses() {
        return totalExpenses;
    }

    @Override
    public String getName() {
        return name;
    }
}
