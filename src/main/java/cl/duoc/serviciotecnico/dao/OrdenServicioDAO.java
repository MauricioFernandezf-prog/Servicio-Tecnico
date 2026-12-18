package cl.duoc.serviciotecnico.dao;

import cl.duoc.serviciotecnico.model.Cliente;
import cl.duoc.serviciotecnico.model.OrdenServicio;
import java.util.List;

public interface OrdenServicioDAO {
    int obtenerSiguienteFolio() throws PersistenciaException;
    Cliente buscarClientePorRut(long rutNumero, String rutDv) throws PersistenciaException;
    void guardarOrden(OrdenServicio orden) throws PersistenciaException;
    List<OrdenServicio> listarOrdenes() throws PersistenciaException;
    void actualizarEstado(int numeroRegistro, String nuevoEstado) throws PersistenciaException;
    void eliminarOrden(int numeroRegistro) throws PersistenciaException;
}
