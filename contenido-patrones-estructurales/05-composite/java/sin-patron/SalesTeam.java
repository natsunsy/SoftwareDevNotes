import java.util.ArrayList;
import java.util.List;

public class SalesTeam {

    private String name;
    private List<Manager> managers;
    private List<Salesperson> salespeople;

    public SalesTeam(String name) {
        this.name = name;
        this.managers = new ArrayList<>();
        this.salespeople = new ArrayList<>();
    }

    public void addManager(Manager manager) {
        managers.add(manager);
    }

    public void addSalesperson(Salesperson salesperson) {
        salespeople.add(salesperson);
    }

    // El equipo tiene métodos DISTINTOS para pagar a cada tipo
    public void payExpensesToManagers(double amount) {
        for (Manager m : managers) {
            m.payExpenses(amount / (managers.size() + salespeople.size()));
        }
    }

    public void payExpensesToSalespeople(double amount) {
        for (Salesperson s : salespeople) {
            s.payExpenses(amount / (managers.size() + salespeople.size()));
        }
    }

    public double getTotalExpenses() {
        double total = 0;
        for (Manager m : managers) {
            total += m.getTotalExpenses();
        }
        for (Salesperson s : salespeople) {
            total += s.getTotalExpenses();
        }
        return total;
    }
}
