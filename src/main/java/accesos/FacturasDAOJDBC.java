package accesos;

import java.sql.*;
import java.time.LocalDate;

public class FacturasDAOJDBC implements FacturasDAO{
    public void crearFactura(LocalDate fecha, double total){
        final String SQL = "INSERT INTO facturas(fecha, total) VALUES (?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement st = conn.prepareStatement(SQL)) {
            st.setDate(1, Date.valueOf(fecha));
            st.setDouble(2, total);
            int fila = st.executeUpdate();
            if (fila<=0){
                throw new RuntimeException("Error al guardar factura");
            }
        }catch(SQLException e){
            throw new RuntimeException("Error al guardar factura", e);
        }
    }
}
