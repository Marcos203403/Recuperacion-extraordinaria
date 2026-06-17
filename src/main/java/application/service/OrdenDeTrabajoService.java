package application.service;

import application.dto.OrdenDeTrabajoDTO;
import application.service.exceptions.VehiculoNoEncontradoException;
import domain.OrdenDeTrabajo;
import domain.repository.OrdenDeTrabajoRepository;
import domain.repository.VehiculoRepository;
import java.util.ArrayList;
import java.util.List;

public class OrdenDeTrabajoService {

    private OrdenDeTrabajoRepository ordenRepo;
    private VehiculoRepository vehiculoRepo;

    public OrdenDeTrabajoService(OrdenDeTrabajoRepository ordenRepo, VehiculoRepository vehiculoRepo) {
        this.ordenRepo = ordenRepo;
        this.vehiculoRepo = vehiculoRepo;
    }

    public OrdenDeTrabajoDTO crearOrden(int idVehiculo, String averia) throws VehiculoNoEncontradoException {

        if (averia == null || averia.trim().isEmpty()) {
            throw new IllegalArgumentException("La averia no puede estar vacia.");
        }

        if (!vehiculoRepo.existeVehiculo(idVehiculo)) {
            throw new VehiculoNoEncontradoException("El vehículo con ID " + idVehiculo + " no está registrado.");
        }


        // Creamos la orden en la memoria y le metemos los datos

        OrdenDeTrabajo orden = new OrdenDeTrabajo();
        orden.setIdVehiculo(idVehiculo);
        orden.setDescripcionAveria(averia);
        orden.setEstado("PENDIENTE");

        OrdenDeTrabajo guardada = ordenRepo.guardar(orden);

        // Transformamos la entidad en un DTO (un paquete seguro) para mandarlo a la pantalla
        return new OrdenDeTrabajoDTO(guardada.getId(), guardada.getDescripcionAveria(), guardada.getEstado());
    }

    public List<OrdenDeTrabajoDTO> listarPendientes() {

        List<OrdenDeTrabajo> pendientes = ordenRepo.buscarPendientes();

        List<OrdenDeTrabajoDTO> listaDTO = new ArrayList<>();

        // Por cada orden de trabajo "o" dentro de las ordenes pendientes, se crea un DTO con sus datos y se mete en la caja vacia.
        for (OrdenDeTrabajo o : pendientes) {

            listaDTO.add(new OrdenDeTrabajoDTO(o.getId(), o.getDescripcionAveria(), o.getEstado()));
        }

        return listaDTO;
    }
}