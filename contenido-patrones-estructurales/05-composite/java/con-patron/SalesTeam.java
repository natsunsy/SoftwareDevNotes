import java.util.ArrayList;
import java.util.List;

public class SalesTeam implements Employee {

    private String name;
    private List<Employee> members;

    public SalesTeam(String name) {
        this.name = name;
        this.members = new ArrayList<>();
    }

    public void add(Employee employee) {
        members.add(employee);
    }

    public void remove(Employee employee) {
        members.remove(employee);
    }

    @Override
    public void payExpenses(double amount) {
        double share = members.isEmpty() ? 0 : amount / members.size();
        for (Employee member : members) {
            member.payExpenses(share);
        }
    }

    @Override
    public double getTotalExpenses() {
        double total = 0;
        for (Employee member : members) {
            total += member.getTotalExpenses();
        }
        return total;
    }

    @Override
    public String getName() {
        return name;
    }
}
