package accesos;

import java.time.LocalDate;

public interface FacturasDAO {
    void crearFactura(LocalDate fecha, double total);

}
