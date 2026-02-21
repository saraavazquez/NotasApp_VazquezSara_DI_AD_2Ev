package com.sara;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

// Clase de utilidad para gestionar la SessionFactory de Hibernate. La SessionFactory es el objeto principal de Hibernate y se encarga de crear las sesiones que permiten interactuar con la base de datos.
// Esta clase la crea una sola vez y la reutiliza durante toda la aplicación.

public class HibernateUtil {

    // Instancia única de SessionFactory
    private static final SessionFactory sessionFactory = buildSessionFactory();

    // Método privado que crea la SessionFactory a partir del archivo de configuración hibernate.cfg.xml.

    private static SessionFactory buildSessionFactory() {
        try {
            // Carga la configuración y construye la SessionFactory
            return new Configuration().configure().buildSessionFactory();
        } catch (Throwable ex) {
            // En caso de error, se muestra por consola
            System.err.println("Error al crear SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    // Método público para obtener la SessionFactory. Se utiliza desde cualquier parte del programa para abrir sesiones con la base de datos.

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
