package cl.duoc.serviciotecnico.model;

public class Computador extends Equipo {
    private String procesador;
    private String placaBase;
    private String ram;
    private String almacenamiento;
    private String tipoAlmacenamiento;
    private String fuenteAlimentacion;
    private String tarjetaGrafica;
    private boolean incluyeMantencion;

    public Computador(String codigo, String marca, String modelo, boolean sinSerie, String numeroSerie,
                      boolean revisionActiva, boolean cambioDirecto, double costoBase, String observaciones,
                      String procesador, String placaBase, String ram, String almacenamiento,
                      String tipoAlmacenamiento, String fuenteAlimentacion, String tarjetaGrafica,
                      boolean incluyeMantencion) {
        super(codigo, marca, modelo, sinSerie, numeroSerie, revisionActiva, cambioDirecto, costoBase, observaciones);
        this.procesador = procesador;
        this.placaBase = placaBase;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
        this.tipoAlmacenamiento = tipoAlmacenamiento;
        this.fuenteAlimentacion = fuenteAlimentacion;
        this.tarjetaGrafica = tarjetaGrafica;
        this.incluyeMantencion = incluyeMantencion;
    }

    @Override
    public String getTipoEquipo() { return "Computador"; }

    @Override
    public void mostrarInformacion() {
        System.out.println("[Computador] " + marca + " " + modelo + " | CPU: " + procesador
                + " | Placa: " + placaBase + " | RAM: " + ram
                + " | Almacenamiento: " + almacenamiento + " (" + tipoAlmacenamiento + ")"
                + " | Fuente: " + fuenteAlimentacion + " | GPU: " + tarjetaGrafica);
    }

    @Override
    public double calcularFinanciamiento() {
        double mantencion = incluyeMantencion ? COSTO_MANTENCION_PC_LAPTOP : 0.0;
        return calcularCostoRevision() + mantencion + costoBase;
    }

    public String getProcesador() { return procesador; }
    public void setProcesador(String procesador) { this.procesador = procesador; }
    public String getPlacaBase() { return placaBase; }
    public void setPlacaBase(String placaBase) { this.placaBase = placaBase; }
    public String getRam() { return ram; }
    public void setRam(String ram) { this.ram = ram; }
    public String getAlmacenamiento() { return almacenamiento; }
    public void setAlmacenamiento(String almacenamiento) { this.almacenamiento = almacenamiento; }
    public String getTipoAlmacenamiento() { return tipoAlmacenamiento; }
    public void setTipoAlmacenamiento(String tipoAlmacenamiento) { this.tipoAlmacenamiento = tipoAlmacenamiento; }
    public String getFuenteAlimentacion() { return fuenteAlimentacion; }
    public void setFuenteAlimentacion(String fuenteAlimentacion) { this.fuenteAlimentacion = fuenteAlimentacion; }
    public String getTarjetaGrafica() { return tarjetaGrafica; }
    public void setTarjetaGrafica(String tarjetaGrafica) { this.tarjetaGrafica = tarjetaGrafica; }
    public boolean isIncluyeMantencion() { return incluyeMantencion; }
    public void setIncluyeMantencion(boolean incluyeMantencion) { this.incluyeMantencion = incluyeMantencion; }
}
