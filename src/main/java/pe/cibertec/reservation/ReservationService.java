
package pe.cibertec.reservation;

import java.time.LocalDate;

public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public String register(Reservation reservation) {

        if (reservation.getRoomNumber() == null ||
                !reservation.getRoomNumber().matches("[1-3][0-9]{2}")) {

            return "Ingrese una habitación valida";
        }

        String clientName = reservation.getClientName();

        if (clientName == null ||
                !clientName.matches("[\\p{L} ]+") ||
                clientName.replaceAll("[^\\p{L}]", "").length() < 4) {

            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (reservation.getReservationDate() == null ||
                !reservation.getReservationDate().isAfter(LocalDate.now())) {

            return "Debe ingresar una fecha valida";
        }

        reservationRepository.save(reservation);

        return "El registro ha sido exitoso";
    }
}
