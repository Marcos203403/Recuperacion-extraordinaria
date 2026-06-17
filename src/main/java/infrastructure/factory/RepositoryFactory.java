package infrastructure.factory;

import domain.repository.OrdenDeTrabajoRepository;
import domain.repository.VehiculoRepository;

public abstract class RepositoryFactory {

    public abstract OrdenDeTrabajoRepository getOrdenRepo();
    public abstract VehiculoRepository getVehiculoRepo();

    public static RepositoryFactory getFactory(String tipo) {
        if ("MEMORIA".equals(tipo)) {
            return new MemoriaRepositoryFactory();
        }
        throw new IllegalArgumentException("Entorno de base de datos no soportado");
    }
}