package pe.cibertec.hotelregistrotdd;

import java.time.Clock;
import java.time.LocalDate;

public class RegistroHabitacionService {

    private final HabitacionRepository repository;
    private final Clock clock;

    public RegistroHabitacionService(HabitacionRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }


    public String registrar(String numero, String cliente, LocalDate fecha) {

        if (tieneCamposVacios(numero, cliente, fecha)) {
            return "Debe ingresar los datos requeridos";
        }

        if (!esNumeroHabitacionValido(numero)) {
            return "Ingrese una habitación valida";
        }
        if (!esNombreValido(cliente)) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!esFechaValida(fecha)) {
            return "Debe ingresar una fecha valida";
        }
        repository.guardar(numero, cliente, fecha);

        return "El registro ha sido exitoso";
    }
    private boolean esNumeroHabitacionValido(String numero) {
        return numero.matches("[1-3][0-9]{2}");
    }
    private boolean tieneCamposVacios(String numero, String cliente, LocalDate fecha) {
        return numero == null || numero.isBlank()
                || cliente == null || cliente.isBlank()
                || fecha == null;
    }
    private boolean esNombreValido(String cliente) {
        return cliente.replaceAll("[^\\p{L}]", "").length() >= 4;
    }
    private boolean esFechaValida(LocalDate fecha) {
        return fecha.isAfter(LocalDate.now(clock));
    }
}
