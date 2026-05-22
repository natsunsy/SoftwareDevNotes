public class Client {

    public static void main(String[] args) {
        VacationFacade vacationFacade = new VacationFacade();

        vacationFacade.book("2025-06-15", "2025-06-22");
    }
}
