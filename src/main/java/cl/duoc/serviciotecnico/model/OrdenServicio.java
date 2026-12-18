package cl.duoc.serviciotecnico.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class OrdenServicio {
    private static final AtomicInteger CONTADOR_FOLIO = new AtomicInteger(1);

    private final int numeroRegistro;
    private Cliente cliente;
    private final List<Equipo> equipos;
    private LocalDateTime fechaIngreso;
    private String estado;
    private String comentariosGenerales;
    private boolean firmaConfirmada;

    public OrdenServicio(Cliente cliente, String comentariosGenerales, boolean firmaConfirmada) {
        this.numeroRegistro = CONTADOR_FOLIO.getAndIncrement();
        this.cliente = cliente;
        this.equipos = new ArrayList<>();
        this.fechaIngreso = LocalDateTime.now();
        this.estado = "INGRESADO";
        this.comentariosGenerales = comentariosGenerales;
        this.firmaConfirmada = firmaConfirmada;
    }

    public OrdenServicio(int numeroRegistro, Cliente cliente, String comentariosGenerales, boolean firmaConfirmada) {
        this.numeroRegistro = numeroRegistro;
        this.cliente = cliente;
        this.equipos = new ArrayList<>();
        this.fechaIngreso = LocalDateTime.now();
        this.estado = "INGRESADO";
        this.comentariosGenerales = comentariosGenerales;
        this.firmaConfirmada = firmaConfirmada;
    }

    public void agregarEquipo(Equipo equipo) {
        if (equipo != null) {
            this.equipos.add(equipo);
        }
    }

    public boolean eliminarEquipo(Equipo equipo) {
        return this.equipos.remove(equipo);
    }

    public List<Equipo> getEquipos() {
        return Collections.unmodifiableList(equipos);
    }

    public double calcularTotalOrden() {
        return equipos.stream().mapToDouble(Equipo::calcularFinanciamiento).sum();
    }

    public int getNumeroRegistro() { return numeroRegistro; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public LocalDateTime getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDateTime fechaIngreso) { this.fechaIngreso = fechaIngreso; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getComentariosGenerales() { return comentariosGenerales; }
    public void setComentariosGenerales(String comentariosGenerales) { this.comentariosGenerales = comentariosGenerales; }
    public boolean isFirmaConfirmada() { return firmaConfirmada; }
    public void setFirmaConfirmada(boolean firmaConfirmada) { this.firmaConfirmada = firmaConfirmada; }
}
