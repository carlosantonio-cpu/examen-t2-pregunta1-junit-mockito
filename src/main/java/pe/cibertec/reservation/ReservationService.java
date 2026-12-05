package pe.cibertec.reservation;

public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }


    public String register(Reservation reservation) {

        // Validar formato del número de habitación
        if (reservation.getRoomNumber() == null ||
                !reservation.getRoomNumber().matches("[1-3][0-9]{2}")) {

            return "Ingrese una habitación valida";
        }

        // Validar nombre del cliente
        String clientName = reservation.getClientName();

        if (clientName == null ||
                !clientName.matches("[\\p{L} ]+") ||
                clientName.replaceAll("[^\\p{L}]", "").length() < 4) {

            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        // Guardar reserva si las validaciones son correctas
        reservationRepository.save(reservation);

        return "El registro ha sido exitoso";
    }

}
