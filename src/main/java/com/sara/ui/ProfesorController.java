package com.sara.ui;

import com.sara.HibernateUtil;
import com.sara.model.Nota;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.converter.DoubleStringConverter;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Controlador de la ventana del profesor.
 *
 * Permite:
 * - Visualizar todas las notas de los alumnos.
 * - Editar las notas directamente en la tabla.
 * - Guardar los cambios en la base de datos usando Hibernate.
 * - Volver a la ventana de login.
 */
public class ProfesorController {

    // Tabla principal donde se muestran las notas
    @FXML
    private TableView<Nota> tablaNotas;

    // Columnas de la tabla
    @FXML
    private TableColumn<Nota, String> colAlumno;

    @FXML
    private TableColumn<Nota, String> colModulo;

    @FXML
    private TableColumn<Nota, Double> colNota;

    // Lista observable para trabajar con la tabla
    private ObservableList<Nota> listaNotas;

    /**
     * Método que se ejecuta automáticamente al cargar el FXML.
     * Configura las columnas de la tabla y carga los datos.
     */
    @FXML
    public void initialize() {

        // Columna alumno: muestra el nombre del alumno
        colAlumno.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getAlumno().getNombre()
                )
        );

        // Columna módulo: muestra el nombre del módulo
        colModulo.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getModulo().getNombre()
                )
        );

        // Columna nota: muestra el valor numérico de la nota
        colNota.setCellValueFactory(cell ->
                new SimpleObjectProperty<>(
                        cell.getValue().getValor()
                )
        );

        // Permite editar la columna de notas
        colNota.setCellFactory(TextFieldTableCell.forTableColumn(
                new DoubleStringConverter()
        ));

        // Cuando se edita una nota, se actualiza el objeto en memoria
        colNota.setOnEditCommit(event -> {
            Nota nota = event.getRowValue();
            nota.setValor(event.getNewValue());
        });

        // Hacer la tabla editable
        tablaNotas.setEditable(true);

        // Cargar datos desde la base de datos
        cargarNotas();
    }

    /**
     * Carga todas las notas desde la base de datos
     * utilizando Hibernate.
     */
    private void cargarNotas() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        // Consulta HQL para obtener todas las notas
        List<Nota> notas = session.createQuery("from Nota", Nota.class).list();
        session.close();

        // Convertimos la lista a ObservableList para la tabla
        listaNotas = FXCollections.observableArrayList(notas);
        tablaNotas.setItems(listaNotas);
    }

    /**
     * Evento del botón "Guardar cambios".
     *
     * Recorre todas las notas editadas y las actualiza
     * en la base de datos mediante Hibernate.
     */
    @FXML
    private void handleGuardar() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Guardar cada nota modificada
        for (Nota nota : listaNotas) {
            session.merge(nota);
        }

        tx.commit();
        session.close();

        // Mensaje de confirmación
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Notas guardadas correctamente");
        alert.showAndWait();
    }

    /**
     * Botón "Volver".
     * Cierra la ventana actual y vuelve al login.
     */
    @FXML
    private void handleVolver() throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/login.fxml")
        );

        Scene scene = new Scene(loader.load(), 600, 380);

        Stage stage = new Stage();
        stage.setTitle("Componentes gráficos");
        stage.setScene(scene);
        stage.show();

        // Cerrar ventana actual
        Stage actual = (Stage) tablaNotas.getScene().getWindow();
        actual.close();
    }
}
