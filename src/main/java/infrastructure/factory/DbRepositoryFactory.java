package infrastructure.factory;

import domain.repository.OrdenDeTrabajoRepository;
import domain.repository.VehiculoRepository;
import infrastructure.OrdenDeTrabajoDbRepo;
import infrastructure.VehiculoDbRepo;

// Este es el encargado de dar los repositorios reales conectados a MariaDB
public class DbRepositoryFactory extends RepositoryFactory {

    @Override
    public OrdenDeTrabajoRepository getOrdenRepo() {
        return new OrdenDeTrabajoDbRepo();
    }

    @Override
    public VehiculoRepository getVehiculoRepo() {
        return new VehiculoDbRepo();
    }
}