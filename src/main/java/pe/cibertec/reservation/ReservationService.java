
package pe.cibertec.reservation;

import java.time.LocalDate;

public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public String register(Reservation reservation) {

        if (reservation == null ||
                reservation.getRoomNumber() == null ||
                reservation.getRoomNumber().isBlank() ||
                reservation.getClientName() == null ||
                reservation.getClientName().isBlank() ||
                reservation.getReservationDate() == null) {

            return "Debe ingresar los datos requeridos";
        }

        if (!reservation.getRoomNumber().matches("[1-3][0-9]{2}")) {

            return "Ingrese una habitación valida";
        }

        String clientName = reservation.getClientName();

        if (!clientName.matches("[\\p{L} ]+") ||
                clientName.replaceAll("[^\\p{L}]", "").length() < 4) {

            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (!reservation.getReservationDate().isAfter(LocalDate.now())) {

            return "Debe ingresar una fecha valida";
        }

        reservationRepository.save(reservation);

        return "El registro ha sido exitoso";
    }
}
