package cl.duoc.serviciotecnico.model;

public class Tablet extends Equipo {
    private boolean sinImei;
    private String imei;
    private boolean incluyeTarjetaSD;

    public Tablet(String codigo, String marca, String modelo, boolean sinSerie, String numeroSerie,
                  boolean revisionActiva, boolean cambioDirecto, double costoBase, String observaciones,
                  boolean sinImei, String imei, boolean incluyeTarjetaSD) {
        super(codigo, marca, modelo, sinSerie, numeroSerie, revisionActiva, cambioDirecto, costoBase, observaciones);
        setSinImei(sinImei);
        setImei(imei);
        this.incluyeTarjetaSD = incluyeTarjetaSD;
    }

    public boolean isCampoImeiHabilitado() { return !this.sinImei; }

    public void setSinImei(boolean sinImei) {
        this.sinImei = sinImei;
        if (sinImei) { this.imei = "S/IMEI"; }
    }

    public void setImei(String imei) {
        if (this.sinImei || imei == null || imei.trim().isEmpty()) {
            this.imei = "S/IMEI";
        } else {
            this.imei = imei.trim();
        }
    }

    @Override
    public String getTipoEquipo() { return "Tablet"; }

    @Override
    public void mostrarInformacion() {
        System.out.println("[Tablet] " + marca + " " + modelo + " | Serie: " + numeroSerie
                + " | IMEI: " + imei + " | Tarjeta SD: " + (incluyeTarjetaSD ? "Sí" : "No"));
    }

    @Override
    public double calcularFinanciamiento() {
        return calcularCostoRevision() + costoBase;
    }

    public boolean isSinImei() { return sinImei; }
    public String getImei() { return imei; }
    public boolean isIncluyeTarjetaSD() { return incluyeTarjetaSD; }
    public void setIncluyeTarjetaSD(boolean incluyeTarjetaSD) { this.incluyeTarjetaSD = incluyeTarjetaSD; }
}
