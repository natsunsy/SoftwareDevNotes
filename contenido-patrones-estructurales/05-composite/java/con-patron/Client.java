public class Client {

    public static void main(String[] args) {
        Manager m1 = new Manager("Carlos");
        Salesperson s1 = new Salesperson("Luis");
        Salesperson s2 = new Salesperson("Maria");

        SalesTeam subTeam = new SalesTeam("Subequipo Norte");
        subTeam.add(new Manager("Ana"));
        subTeam.add(new Salesperson("Pedro"));

        SalesTeam rootTeam = new SalesTeam("Equipo Global");
        rootTeam.add(m1);
        rootTeam.add(s1);
        rootTeam.add(s2);
        rootTeam.add(subTeam);  // El equipo contiene otro equipo

        System.out.println("=== Pago de gastos a todo el equipo ===");
        rootTeam.payExpenses(1500);

        System.out.println("\n=== Reporte de gastos ===");
        printReport(rootTeam, 0);
    }

    // El cliente trata todo como Employee, sin instanceof
    private static void printReport(Employee employee, int indent) {
        String prefix = "  ".repeat(indent);
        System.out.println(prefix + employee.getName()
                           + " ($" + employee.getTotalExpenses() + ")");
        // Si fuera necesario distinguir composites (ej. para formateo visual),
        // se usaría un método isComposite() en la interfaz. El cliente
        // principal nunca necesita saber el tipo concreto.
    }
}
