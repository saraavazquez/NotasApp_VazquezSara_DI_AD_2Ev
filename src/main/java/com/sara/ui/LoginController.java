package com.sara.ui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.sara.ui.AlumnoController;

/**
 * Controlador de la ventana de login.
 *
 * Se encarga de:
 * - Validar el usuario y la contraseña.
 * - Determinar el tipo de usuario (profesor o alumno).
 * - Abrir la ventana correspondiente.
 */
public class LoginController {

    // Campo de texto para el usuario
    @FXML
    private TextField txtUsuario;

    // Campo de contraseña
    @FXML
    private PasswordField txtPassword;

    // ComboBox para seleccionar el cargo
    @FXML
    private ComboBox<String> comboCargo;

    /**
     * Método que se ejecuta automáticamente al cargar el FXML.
     * Inicializa el ComboBox con los tipos de usuario.
     */
    @FXML
    public void initialize() {
        comboCargo.getItems().addAll("Profesor", "Alumno");
    }

    /**
     * Evento del botón ENTRAR.
     * Valida los datos introducidos y abre la ventana correspondiente.
     */
    @FXML
    private void handleEntrar() {
        String usuario = txtUsuario.getText();
        String password = txtPassword.getText();
        String cargo = comboCargo.getValue();

        // Comprobación básica de contraseña y selección de cargo
        if (password.equals("uem") && cargo != null) {
            try {
                // Acceso como profesor
                if (cargo.equals("Profesor") && usuario.equalsIgnoreCase("Sara")) {
                    abrirVentanaProfesor();

                    // Acceso como alumno
                } else if (cargo.equals("Alumno") &&
                        (usuario.equalsIgnoreCase("Manuel") ||
                                usuario.equalsIgnoreCase("Isabel"))) {

                    abrirVentanaAlumno(usuario);

                } else {
                    mostrarMensaje("Datos incorrectos");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            mostrarMensaje("Datos incorrectos");
        }
    }

    /**
     * Abre la ventana del profesor.
     */
    private void abrirVentanaProfesor() throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/profesor.fxml")
        );

        Scene scene = new Scene(loader.load(), 600, 400);

        Stage stage = new Stage();
        stage.setTitle("Panel del Profesor");
        stage.setScene(scene);
        stage.show();

        // Cerrar la ventana de login
        Stage loginStage = (Stage) txtUsuario.getScene().getWindow();
        loginStage.close();
    }

    /**
     * Abre la ventana del alumno y le pasa su nombre
     * para cargar sus notas correspondientes.
     */
    private void abrirVentanaAlumno(String nombre) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/alumno.fxml")
        );

        Scene scene = new Scene(loader.load(), 500, 350);

        // Pasamos el nombre del alumno al controlador
        AlumnoController controller = loader.getController();
        controller.setNombreAlumno(nombre);

        Stage stage = new Stage();
        stage.setTitle("Panel del Alumno");
        stage.setScene(scene);
        stage.show();

        // Cerrar login
        Stage loginStage = (Stage) txtUsuario.getScene().getWindow();
        loginStage.close();
    }

    /**
     * Evento del botón LIMPIAR.
     * Borra los campos del formulario.
     */
    @FXML
    private void handleLimpiar() {
        txtUsuario.clear();
        txtPassword.clear();
        comboCargo.setValue(null);
    }

    /**
     * Evento del botón SALIR.
     * Cierra completamente la aplicación.
     */
    @FXML
    private void handleSalir() {
        Platform.exit();
    }

    /**
     * Muestra un mensaje informativo al usuario.
     */
    private void mostrarMensaje(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
