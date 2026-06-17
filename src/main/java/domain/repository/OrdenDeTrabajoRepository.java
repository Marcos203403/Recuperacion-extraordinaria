package domain.repository;

import domain.OrdenDeTrabajo;
import java.util.List;

public interface OrdenDeTrabajoRepository {
    OrdenDeTrabajo guardar(OrdenDeTrabajo orden);
    List<OrdenDeTrabajo> buscarPendientes();
}

