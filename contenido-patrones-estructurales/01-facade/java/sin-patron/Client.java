public class Client {

    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        Flight flight = new Flight();
        CarRental carRental = new CarRental();

        String checkIn = "2025-06-15";
        String checkOut = "2025-06-22";

        hotel.bookHotel(checkIn, checkOut);
        flight.bookOutwardFlight(checkIn);
        flight.bookReturnFlight(checkOut);
        carRental.bookCarRental(checkIn, checkOut);
    }
}
