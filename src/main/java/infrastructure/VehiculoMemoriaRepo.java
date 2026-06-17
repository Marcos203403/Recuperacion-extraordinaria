package infrastructure;

import domain.repository.VehiculoRepository;

public class VehiculoMemoriaRepo implements VehiculoRepository {

    @Override
    public boolean existeVehiculo(int idVehiculo) {
        // Simulamos que los dos coches ya existen para poder hacer pruebas
        return idVehiculo == 1 || idVehiculo == 2;
    }
}