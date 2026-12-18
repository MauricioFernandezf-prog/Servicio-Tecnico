package cl.duoc.serviciotecnico.model;

public interface Financiable {
    double COSTO_REVISION_BASE = 12000.0;
    double COSTO_MANTENCION_PC_LAPTOP = 20000.0;

    double calcularFinanciamiento();
    void obtenerDetallesFinancieros();
}
