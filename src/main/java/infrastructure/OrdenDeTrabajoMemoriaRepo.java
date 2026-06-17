package infrastructure;

import domain.OrdenDeTrabajo;
import domain.repository.OrdenDeTrabajoRepository;
import java.util.ArrayList;
import java.util.List;

public class OrdenDeTrabajoMemoriaRepo implements OrdenDeTrabajoRepository {

    // En lugar de guardar en MariaDB guardamos las ordenes en esta lista de Java
    private List<OrdenDeTrabajo> baseDatos = new ArrayList<>();
    private int idAuto = 1;

    @Override
    public OrdenDeTrabajo guardar(OrdenDeTrabajo orden) {
        orden.setId(idAuto);
        idAuto++;
        baseDatos.add(orden);
        return orden;
    }

    @Override
    public List<OrdenDeTrabajo> buscarPendientes() {
        List<OrdenDeTrabajo> pendientes = new ArrayList<>();

        for (int i = 0; i < baseDatos.size(); i++) {

            OrdenDeTrabajo o = baseDatos.get(i);

            if ("PENDIENTE".equals(o.getEstado())) {
                pendientes.add(o);
            }
        }

        return pendientes;
    }
}