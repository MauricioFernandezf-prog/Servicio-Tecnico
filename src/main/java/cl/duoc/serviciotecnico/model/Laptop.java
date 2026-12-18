package cl.duoc.serviciotecnico.model;

public class Laptop extends Equipo {
    private String ram;
    private String almacenamiento;
    private boolean incluyeCargador;
    private boolean incluyeMantencion;

    public Laptop(String codigo, String marca, String modelo, boolean sinSerie, String numeroSerie,
                  boolean revisionActiva, boolean cambioDirecto, double costoBase, String observaciones,
                  String ram, String almacenamiento, boolean incluyeCargador, boolean incluyeMantencion) {
        super(codigo, marca, modelo, sinSerie, numeroSerie, revisionActiva, cambioDirecto, costoBase, observaciones);
        this.ram = ram;
        this.almacenamiento = almacenamiento;
        this.incluyeCargador = incluyeCargador;
        this.incluyeMantencion = incluyeMantencion;
    }

    @Override
    public String getTipoEquipo() { return "Laptop"; }

    @Override
    public void mostrarInformacion() {
        System.out.println("[Laptop] " + marca + " " + modelo + " | RAM: " + ram
                + " | Almacenamiento: " + almacenamiento
                + " | Cargador: " + (incluyeCargador ? "Sí" : "No"));
    }

    @Override
    public double calcularFinanciamiento() {
        double mantencion = incluyeMantencion ? COSTO_MANTENCION_PC_LAPTOP : 0.0;
        return calcularCostoRevision() + mantencion + costoBase;
    }

    public String getRam() { return ram; }
    public void setRam(String ram) { this.ram = ram; }
    public String getAlmacenamiento() { return almacenamiento; }
    public void setAlmacenamiento(String almacenamiento) { this.almacenamiento = almacenamiento; }
    public boolean isIncluyeCargador() { return incluyeCargador; }
    public void setIncluyeCargador(boolean incluyeCargador) { this.incluyeCargador = incluyeCargador; }
    public boolean isIncluyeMantencion() { return incluyeMantencion; }
    public void setIncluyeMantencion(boolean incluyeMantencion) { this.incluyeMantencion = incluyeMantencion; }
}
