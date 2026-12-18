package cl.duoc.serviciotecnico.model;

public class Otro extends Equipo {
    private String tipoAparato;

    public Otro(String codigo, String tipoAparato, String marca, String modelo,
                boolean sinSerie, String numeroSerie, boolean revisionActiva,
                boolean cambioDirecto, double costoBase, String observaciones) {
        super(codigo, marca, modelo, sinSerie, numeroSerie, revisionActiva, cambioDirecto, costoBase, observaciones);
        setTipoAparato(tipoAparato);
    }

    public void setTipoAparato(String tipoAparato) {
        if (tipoAparato != null && tipoAparato.length() > 100) {
            throw new IllegalArgumentException("El tipo de aparato no puede exceder los 100 caracteres.");
        }
        this.tipoAparato = tipoAparato;
    }

    @Override
    public String getTipoEquipo() { return "Otro (" + tipoAparato + ")"; }

    @Override
    public void mostrarInformacion() {
        System.out.println("[Otro - " + tipoAparato + "] " + marca + " " + modelo + " | Serie: " + numeroSerie);
    }

    @Override
    public double calcularFinanciamiento() {
        return calcularCostoRevision() + costoBase;
    }

    public String getTipoAparato() { return tipoAparato; }
}
