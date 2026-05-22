class Flight {
    bookOutwardFlight(date) {
        console.log(`Vuelo de ida reservado para el ${date}`);
    }

    bookReturnFlight(date) {
        console.log(`Vuelo de regreso reservado para el ${date}`);
    }
}

module.exports = Flight;
