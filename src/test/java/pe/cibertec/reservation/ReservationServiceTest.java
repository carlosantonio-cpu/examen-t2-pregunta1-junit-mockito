
package pe.cibertec.reservation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    @Mock
    private ReservationRepository reservationRepository;

    @InjectMocks
    private ReservationService reservationService;

    @Test
    @DisplayName("TC-01: Registrar una habitación con datos válidos")
    void shouldRegisterReservationWithValidData() {

        Reservation reservation = new Reservation(
                "123",
                "Carlos",
                LocalDate.now().plusDays(1)
        );

        String result = reservationService.register(reservation);

        assertAll(
                () -> assertEquals(
                        "El registro ha sido exitoso",
                        result
                ),
                () -> verify(reservationRepository).save(reservation)
        );
    }

    @Test
    @DisplayName("TC-02: Rechazar una habitación con formato inválido")
    void shouldRejectReservationWithInvalidRoomNumber() {

        Reservation reservation = new Reservation(
                "A23",
                "Carlos",
                LocalDate.now().plusDays(1)
        );

        String result = reservationService.register(reservation);

        assertAll(
                () -> assertEquals(
                        "Ingrese una habitación valida",
                        result
                ),
                () -> verify(reservationRepository, never()).save(reservation)
        );
    }


    @Test
    @DisplayName("TC-03: Rechazar un nombre de cliente inválido")
    void shouldRejectReservationWithInvalidClientName() {

        Reservation reservation = new Reservation(
                "123",
                "Ana",
                LocalDate.now().plusDays(1)
        );

        String result = reservationService.register(reservation);

        assertAll(
                () -> assertEquals(
                        "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                        result
                ),
                () -> verify(reservationRepository, never()).save(reservation)
        );
    }

    @Test
    @DisplayName("TC-04: Rechazar una fecha de reserva inválida")
    void shouldRejectReservationWithInvalidDate() {

        Reservation reservation = new Reservation(
                "123",
                "Carlos",
                LocalDate.now()
        );

        String result = reservationService.register(reservation);

        assertAll(
                () -> assertEquals(
                        "Debe ingresar una fecha valida",
                        result
                ),
                () -> verify(reservationRepository, never()).save(reservation)
        );
    }


}
