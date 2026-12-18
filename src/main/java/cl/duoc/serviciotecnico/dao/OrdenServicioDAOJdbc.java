package cl.duoc.serviciotecnico.dao;

import cl.duoc.serviciotecnico.conexion.ConexionBD;
import cl.duoc.serviciotecnico.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrdenServicioDAOJdbc implements OrdenServicioDAO {

    @Override
    public int obtenerSiguienteFolio() throws PersistenciaException {
        String sql = "SELECT COALESCE(MAX(numero_registro), 0) + 1 AS siguiente FROM orden_servicio";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("siguiente");
            }
            return 1;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener el siguiente folio: " + e.getMessage(), e);
        }
    }

    @Override
    public Cliente buscarClientePorRut(long rutNumero, String rutDv) throws PersistenciaException {
        String sql = "SELECT id_cliente, rut_numero, rut_dv, nombre, tipo_contacto, telefono, correo, firma " +
                     "FROM cliente WHERE rut_numero = ? AND rut_dv = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, rutNumero);
            ps.setString(2, rutDv.toUpperCase());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getLong("rut_numero"),
                        rs.getString("rut_dv"),
                        rs.getString("nombre"),
                        Cliente.TipoContacto.valueOf(rs.getString("tipo_contacto")),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("firma")
                    );
                }
                return null;
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar cliente por RUT: " + e.getMessage(), e);
        }
    }

    @Override
    public void guardarOrden(OrdenServicio orden) throws PersistenciaException {
        String sqlCliente = "INSERT INTO cliente (rut_numero, rut_dv, nombre, tipo_contacto, telefono, correo, firma) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?) " +
                            "ON DUPLICATE KEY UPDATE id_cliente=LAST_INSERT_ID(id_cliente), " +
                            "nombre=VALUES(nombre), tipo_contacto=VALUES(tipo_contacto), " +
                            "telefono=VALUES(telefono), correo=VALUES(correo), firma=VALUES(firma)";
        String sqlOrden = "INSERT INTO orden_servicio (numero_registro, id_cliente, fecha_ingreso, estado, comentarios_generales, firma_confirmada) " +
                          "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection()) {
            conn.setAutoCommit(false);
            try {
                Cliente c = orden.getCliente();
                try (PreparedStatement psC = conn.prepareStatement(sqlCliente, Statement.RETURN_GENERATED_KEYS)) {
                    psC.setLong(1, c.getRutNumero());
                    psC.setString(2, c.getRutDv());
                    psC.setString(3, c.getNombre());
                    psC.setString(4, c.getTipoContacto().name());
                    psC.setString(5, c.getTelefono());
                    psC.setString(6, c.getCorreo());
                    psC.setString(7, c.getFirma());
                    psC.executeUpdate();
                    try (ResultSet keys = psC.getGeneratedKeys()) {
                        if (keys.next()) {
                            c.setIdCliente(keys.getInt(1));
                        }
                    }
                }
                try (PreparedStatement psO = conn.prepareStatement(sqlOrden)) {
                    psO.setInt(1, orden.getNumeroRegistro());
                    psO.setInt(2, c.getIdCliente());
                    psO.setTimestamp(3, Timestamp.valueOf(orden.getFechaIngreso()));
                    psO.setString(4, orden.getEstado());
                    psO.setString(5, orden.getComentariosGenerales());
                    psO.setBoolean(6, orden.isFirmaConfirmada());
                    psO.executeUpdate();
                }
                conn.commit();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar orden de servicio: " + e.getMessage(), e);
        }
    }

    @Override
    public List<OrdenServicio> listarOrdenes() throws PersistenciaException {
        List<OrdenServicio> lista = new ArrayList<>();
        String sql = "SELECT o.numero_registro, o.fecha_ingreso, o.estado, o.comentarios_generales, o.firma_confirmada, " +
                     "c.id_cliente, c.rut_numero, c.rut_dv, c.nombre, c.tipo_contacto, c.telefono, c.correo, c.firma " +
                     "FROM orden_servicio o JOIN cliente c ON o.id_cliente = c.id_cliente ORDER BY o.numero_registro DESC";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente c = new Cliente(
                    rs.getInt("id_cliente"),
                    rs.getLong("rut_numero"),
                    rs.getString("rut_dv"),
                    rs.getString("nombre"),
                    Cliente.TipoContacto.valueOf(rs.getString("tipo_contacto")),
                    rs.getString("telefono"),
                    rs.getString("correo"),
                    rs.getString("firma")
                );
                OrdenServicio o = new OrdenServicio(
                    rs.getInt("numero_registro"),
                    c,
                    rs.getString("comentarios_generales"),
                    rs.getBoolean("firma_confirmada")
                );
                o.setFechaIngreso(rs.getTimestamp("fecha_ingreso").toLocalDateTime());
                o.setEstado(rs.getString("estado"));
                lista.add(o);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar órdenes: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public void actualizarEstado(int numeroRegistro, String nuevoEstado) throws PersistenciaException {
        String sql = "UPDATE orden_servicio SET estado = ? WHERE numero_registro = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setInt(2, numeroRegistro);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar estado: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminarOrden(int numeroRegistro) throws PersistenciaException {
        String sql = "DELETE FROM orden_servicio WHERE numero_registro = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numeroRegistro);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar orden: " + e.getMessage(), e);
        }
    }
}
