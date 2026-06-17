package application.service;

import application.service.exceptions.VehiculoNoEncontradoException;
import domain.repository.OrdenDeTrabajoRepository;
import domain.repository.VehiculoRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OrdenDeTrabajoServiceTest {

    @Test
    public void dadoVehiculoInexistente_cuandoCrearOrden_entoncesLanzaExcepcion() {

        OrdenDeTrabajoRepository mockOrdenRepo = mock(OrdenDeTrabajoRepository.class);
        VehiculoRepository mockVehiculoRepo = mock(VehiculoRepository.class);

        when(mockVehiculoRepo.existeVehiculo(99)).thenReturn(false);

        OrdenDeTrabajoService service = new OrdenDeTrabajoService(mockOrdenRepo, mockVehiculoRepo);

        assertThrows(VehiculoNoEncontradoException.class, () -> {
            service.crearOrden(99, "Frenos rotos");
        });
    }
}