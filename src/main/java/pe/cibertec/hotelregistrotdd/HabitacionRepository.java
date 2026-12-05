package pe.cibertec.hotelregistrotdd;

import java.time.LocalDate;

public interface HabitacionRepository {
    void guardar(String numero, String cliente, LocalDate fecha);
}
