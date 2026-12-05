package pe.cibertec.hotelregistrotdd;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class RegistroHabitacionServiceTest {

    @Mock
    private HabitacionRepository repository;

    private RegistroHabitacionService service;

    @BeforeEach
    void setUp() {
        Clock reloj = Clock.fixed(
                Instant.parse("2026-12-04T12:00:00Z"),
                ZoneOffset.UTC
        );

        service = new RegistroHabitacionService(repository, reloj);
    }
    @Test
    void registrar_conCampoEnBlanco_muestraMensajeDeDatosRequeridos() {
        String resultado = service.registrar(
                "",
                "Carlos",
                LocalDate.of(2026, 12, 20)
        );

        assertEquals("Debe ingresar los datos requeridos", resultado);
        verifyNoInteractions(repository);
    }
    @Test
    void registrar_conNumeroHabitacionInvalido_muestraMensajeDeError() {
        String resultado = service.registrar(
                "400",
                "Carlos",
                LocalDate.of(2026, 12, 20)
        );

        assertEquals("Ingrese una habitación valida", resultado);
        verifyNoInteractions(repository);
    }
    @Test
    void registrar_conNombreMenorACuatroCaracteres_muestraMensajeDeError() {
        String resultado = service.registrar(
                "101",
                "Ana",
                LocalDate.of(2026, 12, 20)
        );

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                resultado
        );
        verifyNoInteractions(repository);
    }
    @Test
    void registrar_conFechaActual_muestraMensajeDeError() {
        String resultado = service.registrar(
                "101",
                "Carlos",
                LocalDate.of(2026, 12, 4)
        );

        assertEquals("Debe ingresar una fecha valida", resultado);
        verifyNoInteractions(repository);
    }
    @Test
    void registrar_conDatosValidos_guardaHabitacionY_muestraMensajeExitoso() {
        LocalDate fecha = LocalDate.of(2026, 12, 20);

        String resultado = service.registrar(
                "101",
                "Carlos",
                fecha
        );

        assertEquals("El registro ha sido exitoso", resultado);
        verify(repository).guardar("101", "Carlos", fecha);
    }
}
