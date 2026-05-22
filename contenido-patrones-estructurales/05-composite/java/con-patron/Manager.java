public class Manager implements Employee {

    private String name;
    private double totalExpenses;

    public Manager(String name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    @Override
    public void payExpenses(double amount) {
        totalExpenses += amount;
        System.out.println("  [Manager] " + name + " recibe $" + amount);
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
