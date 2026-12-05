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

        return null;
    }

    private boolean tieneCamposVacios(String numero, String cliente, LocalDate fecha) {
        return numero == null || numero.isBlank()
                || cliente == null || cliente.isBlank()
                || fecha == null;
    }


}
