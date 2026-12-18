package cl.duoc.serviciotecnico.model;

public abstract class Equipo implements Financiable {
    protected String codigo;
    protected String marca;
    protected String modelo;
    protected boolean sinSerie;
    protected String numeroSerie;
    protected boolean revisionActiva;
    protected boolean cambioDirecto;
    protected double costoBase;
    protected String observaciones;

    public Equipo(String codigo, String marca, String modelo, boolean sinSerie,
                  String numeroSerie, boolean revisionActiva, boolean cambioDirecto,
                  double costoBase, String observaciones) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        setSinSerie(sinSerie);
        setNumeroSerie(numeroSerie);
        this.revisionActiva = revisionActiva;
        this.cambioDirecto = cambioDirecto;
        this.costoBase = costoBase;
        setObservaciones(observaciones);
    }

    public boolean isCampoSerieHabilitado() {
        return !this.sinSerie;
    }

    public void setSinSerie(boolean sinSerie) {
        this.sinSerie = sinSerie;
        if (sinSerie) {
            this.numeroSerie = "S/N";
        }
    }

    public void setNumeroSerie(String numeroSerie) {
        if (this.sinSerie || numeroSerie == null || numeroSerie.trim().isEmpty()) {
            this.numeroSerie = "S/N";
        } else {
            this.numeroSerie = numeroSerie.trim();
        }
    }

    public void setObservaciones(String observaciones) {
        if (observaciones != null && observaciones.length() > 500) {
            throw new IllegalArgumentException("Las observaciones no pueden exceder los 500 caracteres.");
        }
        this.observaciones = observaciones;
    }

    public double calcularCostoRevision() {
        return this.revisionActiva ? COSTO_REVISION_BASE : 0.0;
    }

    public abstract String getTipoEquipo();
    public abstract void mostrarInformacion();

    @Override
    public abstract double calcularFinanciamiento();

    @Override
    public void obtenerDetallesFinancieros() {
        System.out.println("Equipo: " + marca + " " + modelo + " (Código: " + codigo + ")");
        System.out.println("Serie: " + numeroSerie + " | Revisión activa: " + revisionActiva);
        System.out.println("Costo Base / Repuesto: $" + costoBase);
        System.out.println("Total Calculado: $" + calcularFinanciamiento());
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public boolean isSinSerie() { return sinSerie; }
    public String getNumeroSerie() { return numeroSerie; }
    public boolean isRevisionActiva() { return revisionActiva; }
    public void setRevisionActiva(boolean revisionActiva) { this.revisionActiva = revisionActiva; }
    public boolean isCambioDirecto() { return cambioDirecto; }
    public void setCambioDirecto(boolean cambioDirecto) { this.cambioDirecto = cambioDirecto; }
    public double getCostoBase() { return costoBase; }
    public void setCostoBase(double costoBase) { this.costoBase = costoBase; }
    public String getObservaciones() { return observaciones; }
}
