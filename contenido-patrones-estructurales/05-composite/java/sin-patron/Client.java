public class Client {

    public static void main(String[] args) {
        Manager m1 = new Manager("Carlos");
        Manager m2 = new Manager("Ana");
        Salesperson s1 = new Salesperson("Luis");
        Salesperson s2 = new Salesperson("Maria");

        SalesTeam teamA = new SalesTeam("Equipo Alpha");
        teamA.addManager(m1);
        teamA.addSalesperson(s1);

        SalesTeam teamB = new SalesTeam("Equipo Beta");
        teamB.addManager(m2);
        teamB.addSalesperson(s2);

        // El cliente NO puede tratar equipos como empleados
        // Debe saber que teamA NO es un Manager ni un Salesperson
        // y llamar a métodos específicos para equipos
        m1.payExpenses(500);
        s1.payExpenses(300);
        teamA.payExpensesToManagers(1000);      // método distinto
        teamA.payExpensesToSalespeople(1000);   // método distinto

        // Para reportar, debe iterar manualmente por cada tipo
        System.out.println("\n--- Reporte de gastos (manual) ---");
        System.out.println(m1.getName() + ": $" + m1.getTotalExpenses());
        System.out.println(s1.getName() + ": $" + s1.getTotalExpenses());
        System.out.println("Equipo " + teamA.getClass().getSimpleName()
                           + ": $" + teamA.getTotalExpenses());
    }
}
