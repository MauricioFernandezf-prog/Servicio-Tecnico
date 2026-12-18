package cl.duoc.serviciotecnico.controller;

import cl.duoc.serviciotecnico.dao.OrdenServicioDAO;
import cl.duoc.serviciotecnico.dao.OrdenServicioDAOJdbc;
import cl.duoc.serviciotecnico.dao.PersistenciaException;
import cl.duoc.serviciotecnico.model.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.time.format.DateTimeFormatter;

public class MainController {

    @FXML private TextField txtRutNumero, txtRutDv, txtNombre, txtTelefono, txtCorreo, txtFirma, txtComentariosOrden;
    @FXML private ComboBox<Cliente.TipoContacto> cmbTipoContacto;
    @FXML private CheckBox chkFirmaConfirmada;

    @FXML private ComboBox<String> cmbTipoEquipo;
    @FXML private TextField txtCodigo, txtMarca, txtModelo, txtSerie, txtCostoBase;
    @FXML private CheckBox chkSinSerie, chkRevisionActiva, chkCambioDirecto;
    @FXML private VBox panelCamposEspecificos;
    @FXML private TextArea txtObservaciones;

    @FXML private TableView<Equipo> tablaEquiposActuales;
    @FXML private TableColumn<Equipo, String> colEqCodigo, colEqTipo, colEqMarcaModelo, colEqSerie, colEqTotal;
    @FXML private Label lblTotalOrden;

    @FXML private TextField txtBuscarOrden;
    @FXML private TableView<OrdenServicio> tablaOrdenes;
    @FXML private TableColumn<OrdenServicio, String> colOrdFolio, colOrdCliente, colOrdFecha, colOrdEquipos, colOrdEstado, colOrdTotal;
    @FXML private ComboBox<String> cmbNuevoEstado;

    private final ObservableList<Equipo> equiposActuales = FXCollections.observableArrayList();
    private final ObservableList<OrdenServicio> ordenesRegistradas = FXCollections.observableArrayList();
    private final OrdenServicioDAO dao = new OrdenServicioDAOJdbc();

    private TextField txtImei = new TextField();
    private CheckBox chkSinImei = new CheckBox("Sin IMEI (S/IMEI)");
    private CheckBox chkSd = new CheckBox("Incluye Tarjeta SD");
    private TextField txtRam = new TextField();
    private TextField txtAlmacenamiento = new TextField();
    private CheckBox chkCargador = new CheckBox("Incluye Cargador");
    private CheckBox chkMantencion = new CheckBox("Incluye Mantención ($20.000)");
    private TextField txtTipoOtro = new TextField();

    @FXML
    public void initialize() {
        cmbTipoContacto.setItems(FXCollections.observableArrayList(Cliente.TipoContacto.values()));
        cmbTipoContacto.getSelectionModel().selectFirst();

        cmbTipoEquipo.setItems(FXCollections.observableArrayList("Celular", "Tablet", "Laptop", "Computador", "Otro"));
        cmbTipoEquipo.getSelectionModel().selectFirst();

        cmbNuevoEstado.setItems(FXCollections.observableArrayList("INGRESADO", "EN REVISIÓN", "LISTO", "ENTREGADO"));
        cmbNuevoEstado.getSelectionModel().selectFirst();

        chkSinSerie.selectedProperty().addListener((obs, oldV, newV) -> {
            txtSerie.setDisable(newV);
            if (newV) txtSerie.setText("S/N");
            else txtSerie.clear();
        });

        chkSinImei.selectedProperty().addListener((obs, oldV, newV) -> {
            txtImei.setDisable(newV);
            if (newV) txtImei.setText("S/IMEI");
            else txtImei.clear();
        });

        configurarTablas();
        actualizarCamposEspecificos();
        cargarOrdenesDesdeBD();
    }

    private void configurarTablas() {
        colEqCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigo()));
        colEqTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTipoEquipo()));
        colEqMarcaModelo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getMarca() + " " + d.getValue().getModelo()));
        colEqSerie.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNumeroSerie()));
        colEqTotal.setCellValueFactory(d -> new SimpleStringProperty(String.format("$%.0f", d.getValue().calcularFinanciamiento())));
        tablaEquiposActuales.setItems(equiposActuales);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        colOrdFolio.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getNumeroRegistro())));
        colOrdCliente.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCliente().getNombre() + " (" + d.getValue().getCliente().getRutCompleto() + ")"));
        colOrdFecha.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getFechaIngreso().format(fmt)));
        colOrdEquipos.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getEquipos().size())));
        colOrdEstado.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEstado()));
        colOrdTotal.setCellValueFactory(d -> new SimpleStringProperty(String.format("$%.0f", d.getValue().calcularTotalOrden())));
        tablaOrdenes.setItems(ordenesRegistradas);
    }

    private void cargarOrdenesDesdeBD() {
        try {
            ordenesRegistradas.setAll(dao.listarOrdenes());
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al cargar órdenes", e.getMessage());
        }
    }

    @FXML
    private void actualizarCamposEspecificos() {
        panelCamposEspecificos.getChildren().clear();
        String tipo = cmbTipoEquipo.getValue();
        if ("Celular".equals(tipo) || "Tablet".equals(tipo)) {
            txtImei.setPromptText("IMEI");
            panelCamposEspecificos.getChildren().addAll(chkSinImei, txtImei, chkSd);
        } else if ("Laptop".equals(tipo)) {
            txtRam.setPromptText("RAM (ej: 16GB)");
            txtAlmacenamiento.setPromptText("Almacenamiento (ej: 512GB NVMe)");
            panelCamposEspecificos.getChildren().addAll(txtRam, txtAlmacenamiento, chkCargador, chkMantencion);
        } else if ("Computador".equals(tipo)) {
            txtRam.setPromptText("RAM (ej: 16GB)");
            txtAlmacenamiento.setPromptText("Almacenamiento (ej: 1TB SSD)");
            panelCamposEspecificos.getChildren().addAll(txtRam, txtAlmacenamiento, chkMantencion);
        } else {
            txtTipoOtro.setPromptText("Tipo de aparato (ej: Consola, Amplificador)");
            panelCamposEspecificos.getChildren().addAll(txtTipoOtro);
        }
    }

    @FXML
    private void buscarClientePorRut() {
        try {
            long rutNum = Long.parseLong(txtRutNumero.getText().trim());
            String dv = txtRutDv.getText().trim().toUpperCase();
            Cliente c = dao.buscarClientePorRut(rutNum, dv);
            if (c != null) {
                txtNombre.setText(c.getNombre());
                cmbTipoContacto.setValue(c.getTipoContacto());
                txtTelefono.setText(c.getTelefono());
                txtCorreo.setText(c.getCorreo());
                txtFirma.setText(c.getFirma());
                mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente encontrado", "Datos cargados para " + c.getNombre());
            } else {
                mostrarAlerta(Alert.AlertType.INFORMATION, "No encontrado", "Cliente no registrado en BD. Puede ingresarlo como nuevo.");
            }
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "RUT inválido", "Ingrese solo números en la parte numérica del RUT.");
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de BD", e.getMessage());
        }
    }

    @FXML
    private void agregarEquipoALista() {
        try {
            String tipo = cmbTipoEquipo.getValue();
            double costo = Double.parseDouble(txtCostoBase.getText().trim());
            Equipo eq;
            if ("Celular".equals(tipo)) {
                eq = new Celular(txtCodigo.getText(), txtMarca.getText(), txtModelo.getText(),
                        chkSinSerie.isSelected(), txtSerie.getText(), chkRevisionActiva.isSelected(),
                        chkCambioDirecto.isSelected(), costo, txtObservaciones.getText(),
                        chkSinImei.isSelected(), txtImei.getText(), chkSd.isSelected());
            } else if ("Tablet".equals(tipo)) {
                eq = new Tablet(txtCodigo.getText(), txtMarca.getText(), txtModelo.getText(),
                        chkSinSerie.isSelected(), txtSerie.getText(), chkRevisionActiva.isSelected(),
                        chkCambioDirecto.isSelected(), costo, txtObservaciones.getText(),
                        chkSinImei.isSelected(), txtImei.getText(), chkSd.isSelected());
            } else if ("Laptop".equals(tipo)) {
                eq = new Laptop(txtCodigo.getText(), txtMarca.getText(), txtModelo.getText(),
                        chkSinSerie.isSelected(), txtSerie.getText(), chkRevisionActiva.isSelected(),
                        chkCambioDirecto.isSelected(), costo, txtObservaciones.getText(),
                        txtRam.getText(), txtAlmacenamiento.getText(), chkCargador.isSelected(), chkMantencion.isSelected());
            } else if ("Computador".equals(tipo)) {
                eq = new Computador(txtCodigo.getText(), txtMarca.getText(), txtModelo.getText(),
                        chkSinSerie.isSelected(), txtSerie.getText(), chkRevisionActiva.isSelected(),
                        chkCambioDirecto.isSelected(), costo, txtObservaciones.getText(),
                        "", "", txtRam.getText(), txtAlmacenamiento.getText(), "SSD", "", "", chkMantencion.isSelected());
            } else {
                eq = new Otro(txtCodigo.getText(), txtTipoOtro.getText(), txtMarca.getText(), txtModelo.getText(),
                        chkSinSerie.isSelected(), txtSerie.getText(), chkRevisionActiva.isSelected(),
                        chkCambioDirecto.isSelected(), costo, txtObservaciones.getText());
            }
            equiposActuales.add(eq);
            recalcularTotal();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Datos inválidos", e.getMessage());
        }
    }

    @FXML
    private void quitarEquipoSeleccionado() {
        Equipo sel = tablaEquiposActuales.getSelectionModel().getSelectedItem();
        if (sel != null) {
            equiposActuales.remove(sel);
            recalcularTotal();
        }
    }

    @FXML
    private void guardarOrdenServicio() {
        try {
            long rutNum = Long.parseLong(txtRutNumero.getText().trim());
            Cliente cliente = new Cliente(0, rutNum, txtRutDv.getText(), txtNombre.getText(),
                    cmbTipoContacto.getValue(), txtTelefono.getText(), txtCorreo.getText(), txtFirma.getText());
            int siguienteFolio = dao.obtenerSiguienteFolio();
            OrdenServicio orden = new OrdenServicio(siguienteFolio, cliente, txtComentariosOrden.getText(), chkFirmaConfirmada.isSelected());
            equiposActuales.forEach(orden::agregarEquipo);

            dao.guardarOrden(orden);
            cargarOrdenesDesdeBD();
            limpiarFormularioCompleto();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Orden guardada", "Folio N° " + orden.getNumeroRegistro() + " registrado en MySQL.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al guardar", e.getMessage());
        }
    }

    @FXML
    private void limpiarFormularioCompleto() {
        txtRutNumero.clear(); txtRutDv.clear(); txtNombre.clear();
        txtTelefono.clear(); txtCorreo.clear(); txtFirma.clear();
        txtComentariosOrden.clear(); chkFirmaConfirmada.setSelected(false);
        equiposActuales.clear();
        recalcularTotal();
    }

    @FXML
    private void actualizarEstadoOrdenSeleccionada() {
        OrdenServicio sel = tablaOrdenes.getSelectionModel().getSelectedItem();
        if (sel != null) {
            try {
                String nuevoEstado = cmbNuevoEstado.getValue();
                dao.actualizarEstado(sel.getNumeroRegistro(), nuevoEstado);
                sel.setEstado(nuevoEstado);
                tablaOrdenes.refresh();
            } catch (PersistenciaException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al actualizar", e.getMessage());
            }
        }
    }

    @FXML
    private void eliminarOrdenSeleccionada() {
        OrdenServicio sel = tablaOrdenes.getSelectionModel().getSelectedItem();
        if (sel != null) {
            try {
                dao.eliminarOrden(sel.getNumeroRegistro());
                ordenesRegistradas.remove(sel);
            } catch (PersistenciaException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
            }
        }
    }

    private void recalcularTotal() {
        double total = equiposActuales.stream().mapToDouble(Equipo::calcularFinanciamiento).sum();
        lblTotalOrden.setText(String.format("Total Orden: $%.0f", total));
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
