package infrastructure;

import domain.repository.VehiculoRepository;
import java.sql.*;

public class VehiculoDbRepo implements VehiculoRepository {
    private final String url = "jdbc:mariadb://localhost:3306/taller";
    private final String user = "root";
    private final String pass = "";

    @Override
    public boolean existeVehiculo(int idVehiculo) {
        String sql = "SELECT id FROM vehiculos WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idVehiculo);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar vehículo en la Base de Datos", e);
        }
    }
}