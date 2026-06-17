package infrastructure.factory;

import domain.repository.OrdenDeTrabajoRepository;
import domain.repository.VehiculoRepository;
import infrastructure.OrdenDeTrabajoMemoriaRepo;
import infrastructure.VehiculoMemoriaRepo;

public class MemoriaRepositoryFactory extends RepositoryFactory {

    @Override
    public OrdenDeTrabajoRepository getOrdenRepo() {
        return new OrdenDeTrabajoMemoriaRepo();
    }
    @Override
    public VehiculoRepository getVehiculoRepo() {
        return new VehiculoMemoriaRepo();
    }
}