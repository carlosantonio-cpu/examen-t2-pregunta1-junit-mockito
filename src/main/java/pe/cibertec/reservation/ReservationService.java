package pe.cibertec.reservation;

public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public String register(Reservation reservation) {

        if (reservation.getRoomNumber() == null ||
                !reservation.getRoomNumber().matches("[1-3][0-9]{2}")) {

            return "Número de habitación inválido";
        }

        reservationRepository.save(reservation);

        return "El registro ha sido exitoso";
    }
}
