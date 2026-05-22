public class VacationFacade {

    private final Hotel hotel;
    private final Flight flight;
    private final CarRental carRental;

    public VacationFacade() {
        this.hotel = new Hotel();
        this.flight = new Flight();
        this.carRental = new CarRental();
    }

    public void book(String checkInDate, String checkOutDate) {
        hotel.bookHotel(checkInDate, checkOutDate);
        flight.bookOutwardFlight(checkInDate);
        flight.bookReturnFlight(checkOutDate);
        carRental.bookCarRental(checkInDate, checkOutDate);
        System.out.println("\n--- Vacaciones reservadas con exito ---");
    }
}
