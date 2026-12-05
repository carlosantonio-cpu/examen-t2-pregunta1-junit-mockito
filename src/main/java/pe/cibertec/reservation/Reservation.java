package pe.cibertec.reservation;

import java.time.LocalDate;

public class Reservation {

    private final String roomNumber;
    private final String clientName;
    private final LocalDate reservationDate;

    public Reservation(String roomNumber, String clientName, LocalDate reservationDate) {
        this.roomNumber = roomNumber;
        this.clientName = clientName;
        this.reservationDate = reservationDate;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getClientName() {
        return clientName;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }
}