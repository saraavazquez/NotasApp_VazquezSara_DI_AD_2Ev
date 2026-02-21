package com.sara;

import com.sara.model.Alumno;
import com.sara.model.Modulo;
import com.sara.model.Nota;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

/** Clase principal de la aplicación.Se encarga de:
  - Iniciar la aplicación JavaFX.
  - Insertar los datos iniciales en la base de datos.
  - Cargar la ventana de login.
 */
public class MainApp extends Application {

    // Método principal de JavaFX. Se ejecuta al iniciar la aplicación.

    @Override
    public void start(Stage stage) throws Exception {

        // Inserta datos iniciales en la base de datos si está vacía
        insertarDatosIniciales();

        // Cargar la ventana de login
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/login.fxml")
        );

        Scene scene = new Scene(loader.load(), 600, 380);

        stage.setTitle("Componentes Gráficos");

        // Cargar icono de la ventana
        var iconUrl = getClass().getResource("/images/ue.jpg");
        if (iconUrl != null) {
            stage.getIcons().add(new javafx.scene.image.Image(iconUrl.toExternalForm()));
        }

        stage.setScene(scene);
        stage.show();
    }

    // Inserta los datos iniciales en la base de datos. Solo se ejecuta si no existen alumnos, para evitar duplicados.

    private void insertarDatosIniciales() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Comprobar si ya hay alumnos
        List<Alumno> alumnos = session.createQuery("from Alumno", Alumno.class).list();
        if (!alumnos.isEmpty()) {
            tx.commit();
            session.close();
            return;
        }

        // Crear alumnos
        Alumno manuel = new Alumno("Manuel");
        Alumno isabel = new Alumno("Isabel");

        session.persist(manuel);
        session.persist(isabel);

        // Crear módulos
        Modulo m1 = new Modulo("Programación Multimedia");
        Modulo m2 = new Modulo("Acceso a Datos");
        Modulo m3 = new Modulo("Desarrollo de Interfaces");
        Modulo m4 = new Modulo("Programación en Python");

        session.persist(m1);
        session.persist(m2);
        session.persist(m3);
        session.persist(m4);

        // Notas de Manuel
        session.persist(new Nota(7, manuel, m1));
        session.persist(new Nota(6, manuel, m2));
        session.persist(new Nota(8, manuel, m3));
        session.persist(new Nota(7, manuel, m4));

        // Notas de Isabel
        session.persist(new Nota(9, isabel, m1));
        session.persist(new Nota(8, isabel, m2));
        session.persist(new Nota(7, isabel, m3));
        session.persist(new Nota(9, isabel, m4));

        tx.commit();
        session.close();
    }

    // Método main: lanza la aplicación JavaFX.
    public static void main(String[] args) {
        launch();
    }
}
