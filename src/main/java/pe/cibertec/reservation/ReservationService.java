package pe.cibertec.reservation;

public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public String register(Reservation reservation) {
        reservationRepository.save(reservation);
        return "El registro ha sido exitoso";
    }
}