# IMC Vital - proyecto NetBeans / GlassFish

Aplicación Java EE 8 MVC con JSP, Servlets, JPA, H2 y JAX-RS.

## Ejecución
1. Abrir esta carpeta como proyecto Maven en NetBeans.
2. Seleccionar JDK 8 o 11 y GlassFish 5.1/6 compatible con `javax.*`.
3. Ejecutar **Clean and Build** y después **Run**.
4. Abrir `http://localhost:8080/IMCVital/`.

La base H2 se crea automáticamente en el directorio del usuario (`~/imcvital-db`).
El histórico de la tabla del panel se obtiene con `GET /IMCVital/api/historial`.
