NotasApp – Desarrollo de Interfaces y Acceso a Datos

Autora
Sara Vázquez Ávila
2º DAM – Módulos: Desarrollo de Interfaces y Acceso a Datos

Descripción del proyecto
Este proyecto consiste en el desarrollo de una aplicación de escritorio en Java que permite la gestión de notas de alumnos en distintos módulos formativos.

La aplicación integra dos áreas fundamentales del ciclo:
• Desarrollo de Interfaces mediante JavaFX y FXML.
• Acceso a Datos mediante Hibernate y base de datos relacional H2.

El objetivo principal es implementar un sistema con diferenciación de roles (profesor y alumno), donde:
• El profesor puede visualizar y modificar las notas.
• El alumno puede consultar únicamente sus propias calificaciones.
La aplicación utiliza una arquitectura estructurada por capas, separando modelo de datos, controladores y vistas.

Objetivos
• Diseñar una interfaz gráfica estructurada utilizando JavaFX.
• Implementar vistas separadas mediante archivos FXML.
• Gestionar la navegación entre ventanas (Login, Profesor, Alumno).
• Implementar autenticación básica por tipo de usuario.
• Diseñar un modelo de datos relacional con entidades JPA.
• Configurar Hibernate como ORM para la persistencia.
• Implementar consultas HQL para obtener datos filtrados.
• Permitir edición de datos en tiempo real desde la interfaz gráfica.
• Gestionar transacciones correctamente en base de datos.

Interfaces utilizadas

Ventana de Login
Incluye:
• Campo de usuario.
• Campo de contraseña.
• Selector de cargo (Profesor / Alumno).
• Botón limpiar.
• Botón entrar.
• Botón salir.
• Imagen corporativa.
Controla la autenticación y redirige a la ventana correspondiente según el rol.

Ventana Profesor
Incluye:
• Tabla editable con columnas: Alumno, Módulo y Nota.
• Posibilidad de modificar directamente las calificaciones.
• Botón guardar cambios para persistir modificaciones en la base de datos.
• Botón volver al login.
La tabla permite edición directa mediante TextFieldTableCell.

Ventana Alumno
Incluye:
• Título dinámico con el nombre del alumno autenticado.
• Tabla con columnas: Módulo y Nota.
• Botón volver al login.
Solo muestra las notas correspondientes al alumno conectado.

Modelo de Datos
La base de datos está compuesta por tres entidades principales:
Alumno
• id (clave primaria autogenerada)
• nombre
Modulo
• id (clave primaria autogenerada)
• nombre
Nota
• id (clave primaria autogenerada)
• valor
• Relación ManyToOne con Alumno
• Relación ManyToOne con Modulo

La entidad Nota actúa como tabla intermedia que relaciona alumnos con módulos.

Funcionamiento de la persistencia
• Se utiliza Hibernate ORM configurado mediante hibernate.cfg.xml.
• HibernateUtil gestiona la creación de la SessionFactory.
• Las consultas se realizan mediante HQL.
• Las modificaciones del profesor se guardan usando transacciones y el método merge().
• La base de datos H2 se genera automáticamente en el primer arranque.
• Si no existen datos, se insertan registros iniciales automáticamente.

Datos iniciales cargados:
Alumnos
• Manuel
• Isabel
Módulos
• Programación Multimedia
• Acceso a Datos
• Desarrollo de Interfaces
• Programación en Python
Cada alumno dispone de una nota asociada a cada módulo.

Credenciales de acceso
Profesor
Usuario: Sara
Contraseña: uem
Cargo: Profesor

Alumnos
Usuario: Manuel
Contraseña: uem
Cargo: Alumno

Usuario: Isabel
Contraseña: uem
Cargo: Alumno

Ejecución del programa
La aplicación se ejecuta como aplicación JavaFX mediante Maven.

Comando de ejecución:
mvn javafx:run

Requisitos:
• Java 17
• Maven
• IntelliJ IDEA u otro IDE compatible

La base de datos no requiere instalación externa, ya que H2 funciona en modo embebido.

Tecnologías utilizadas
• Java 17
• JavaFX
• FXML
• Hibernate ORM
• Jakarta Persistence (JPA)
• H2 Database
• Maven
• Git y GitHub

Estructura del proyecto
NotasApp_VazquezSara_DI_AD_2Ev
│
├── src/main/java/com/sara
│ ├── model
│ │ ├── Alumno.java
│ │ ├── Modulo.java
│ │ └── Nota.java
│ │
│ ├── ui
│ │ ├── LoginController.java
│ │ ├── ProfesorController.java
│ │ └── AlumnoController.java
│ │
│ ├── HibernateUtil.java
│ └── MainApp.java
│
├── src/main/resources
│ ├── fxml
│ │ ├── login.fxml
│ │ ├── profesor.fxml
│ │ └── alumno.fxml
│ │
│ └── images
│
├── pom.xml
└── .gitignore
