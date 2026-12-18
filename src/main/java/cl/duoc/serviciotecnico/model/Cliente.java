package cl.duoc.serviciotecnico.model;

public class Cliente {
    public enum TipoContacto {
        LLAMADA, CORREO
    }

    private int idCliente;
    private long rutNumero;
    private String rutDv;
    private String nombre;
    private TipoContacto tipoContacto;
    private String telefono;
    private String correo;
    private String firma;

    public Cliente(int idCliente, long rutNumero, String rutDv, String nombre,
                   TipoContacto tipoContacto, String telefono, String correo, String firma) {
        this.idCliente = idCliente;
        setRutNumero(rutNumero);
        setRutDv(rutDv);
        setNombre(nombre);
        this.tipoContacto = tipoContacto;
        this.telefono = telefono;
        this.correo = correo;
        this.firma = firma;
    }

    public String getRutCompleto() {
        return rutNumero + "-" + rutDv;
    }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public long getRutNumero() { return rutNumero; }
    public void setRutNumero(long rutNumero) {
        if (rutNumero < 0 || String.valueOf(rutNumero).length() > 8) {
            throw new IllegalArgumentException("El RUT numérico debe tener máximo 9 dígitos.");
        }
        this.rutNumero = rutNumero;
    }

    public String getRutDv() { return rutDv; }
    public void setRutDv(String rutDv) {
        if (rutDv == null || rutDv.trim().length() != 1) {
            throw new IllegalArgumentException("El dígito verificador debe ser de 1 carácter.");
        }
        this.rutDv = rutDv.trim().toUpperCase();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre != null && nombre.length() > 100) {
            throw new IllegalArgumentException("El nombre no puede exceder los 100 caracteres.");
        }
        this.nombre = nombre;
    }

    public TipoContacto getTipoContacto() { return tipoContacto; }
    public void setTipoContacto(TipoContacto tipoContacto) { this.tipoContacto = tipoContacto; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getFirma() { return firma; }
    public void setFirma(String firma) { this.firma = firma; }
}
