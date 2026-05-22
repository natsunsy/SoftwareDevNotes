const Hotel = require('./hotel');
const Flight = require('./flight');
const CarRental = require('./carRental');

class VacationFacade {
    constructor() {
        this.hotel = new Hotel();
        this.flight = new Flight();
        this.carRental = new CarRental();
    }

    book(checkInDate, checkOutDate) {
        this.hotel.bookHotel(checkInDate, checkOutDate);
        this.flight.bookOutwardFlight(checkInDate);
        this.flight.bookReturnFlight(checkOutDate);
        this.carRental.bookCarRental(checkInDate, checkOutDate);
        console.log('\n--- Vacaciones reservadas con éxito ---');
    }
}

module.exports = VacationFacade;
