const Hotel = require('./hotel');
const Flight = require('./flight');
const CarRental = require('./carRental');

const hotel = new Hotel();
const flight = new Flight();
const carRental = new CarRental();

const checkIn = '2025-06-15';
const checkOut = '2025-06-22';

hotel.bookHotel(checkIn, checkOut);
flight.bookOutwardFlight(checkIn);
flight.bookReturnFlight(checkOut);
carRental.bookCarRental(checkIn, checkOut);
