package infrastructure;

import domain.OrdenDeTrabajo;
import domain.repository.OrdenDeTrabajoRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrdenDeTrabajoDbRepo implements OrdenDeTrabajoRepository {

    // Método privado para evitar repetir la conexión 3 veces
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mariadb://localhost:3306/taller", "root", "");
    }

    @Override
    public OrdenDeTrabajo guardar(OrdenDeTrabajo orden) {
        String sql = "INSERT INTO ordenes_trabajo (id_vehiculo, descripcion_averia, estado) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, orden.getIdVehiculo());
            ps.setString(2, orden.getDescripcionAveria());
            ps.setString(3, orden.getEstado());
            ps.executeUpdate();

            // Obtenemos el ID que MariaDB asigno automaticamente
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) orden.setId(rs.getInt(1));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return orden;
    }

    @Override
    public List<OrdenDeTrabajo> buscarPendientes() {
        List<OrdenDeTrabajo> lista = new ArrayList<>();
        String sql = "SELECT * FROM ordenes_trabajo WHERE estado = 'PENDIENTE'";

        try (Connection conn = getConnection();
             ResultSet rs = conn.createStatement().executeQuery(sql)) {

            while (rs.next()) {
                OrdenDeTrabajo o = new OrdenDeTrabajo();
                o.setId(rs.getInt("id"));
                o.setIdVehiculo(rs.getInt("id_vehiculo"));
                o.setDescripcionAveria(rs.getString("descripcion_averia"));
                o.setEstado(rs.getString("estado"));
                lista.add(o);
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return lista;
    }
}