package com.sara.ui;

import com.sara.HibernateUtil;
import com.sara.model.Nota;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.hibernate.Session;
import java.util.List;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Controlador de la ventana del alumno.
 *
 * Esta clase se encarga de:
 * - Mostrar las notas del alumno autenticado.
 * - Cargar los datos desde la base de datos usando Hibernate.
 * - Gestionar la navegación de vuelta al login.
 */
public class AlumnoController {

    // Etiqueta superior donde se muestra el nombre del alumno
    @FXML
    private Label lblTitulo;

    // Tabla donde se muestran las notas
    @FXML
    private TableView<Nota> tablaNotas;

    // Columnas de la tabla
    @FXML
    private TableColumn<Nota, String> colModulo;

    @FXML
    private TableColumn<Nota, Double> colNota;

    // Nombre del alumno que ha iniciado sesión
    private String nombreAlumno;

    /**
     * Método que recibe el nombre del alumno desde el LoginController.
     * Se utiliza para:
     * - Mostrar el nombre correctamente formateado en el título.
     * - Cargar sus notas desde la base de datos.
     */
    public void setNombreAlumno(String nombreAlumno) {
        this.nombreAlumno = nombreAlumno;

        // Formateamos el nombre (primera letra mayúscula)
        String nombreFormateado =
                nombreAlumno.substring(0,1).toUpperCase() +
                        nombreAlumno.substring(1).toLowerCase();

        lblTitulo.setText("Notas de " + nombreFormateado);

        cargarNotas();
    }

    /**
     * Método initialize() que se ejecuta automáticamente
     * al cargar el archivo FXML.
     *
     * Aquí configuramos cómo se muestran los datos en la tabla.
     */
    @FXML
    public void initialize() {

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
    }

    /**
     * Carga las notas del alumno desde la base de datos
     * utilizando una consulta HQL con Hibernate.
     */
    private void cargarNotas() {

        // Abrimos sesión con Hibernate
        Session session = HibernateUtil.getSessionFactory().openSession();

        // Consulta HQL para obtener las notas del alumno actual
        List<Nota> notas = session.createQuery(
                        "from Nota where lower(alumno.nombre) = :nombre", Nota.class)
                .setParameter("nombre", nombreAlumno.toLowerCase())
                .list();

        session.close();

        // Convertimos la lista en ObservableList para JavaFX
        tablaNotas.setItems(FXCollections.observableArrayList(notas));
    }

    /**
     * Botón "Volver".
     * Cierra la ventana actual y vuelve a mostrar el login.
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

        // Cerramos la ventana actual
        Stage actual = (Stage) tablaNotas.getScene().getWindow();
        actual.close();
    }
}
