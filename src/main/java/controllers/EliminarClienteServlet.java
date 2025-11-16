package controllers;

import dao.ClienteDAO;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

/**
 * Servlet encargado de eliminar un cliente por su ID.
 * - Valida que el parámetro "id" exista y sea numérico.
 * - Llama al DAO para ejecutar el DELETE.
 * - Coloca mensajes en sesión para feedback en la vista.
 *
 * Autor: Yudi Mira
 * Evidencia: GA7-220501096-AA3-EV01
 */

public class EliminarClienteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Maneja peticiones GET para eliminar un cliente.
     * Espera un parámetro "id" con el identificador del cliente.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Recuperar el parámetro id de la petición
        String idParam = request.getParameter("id");

        // Validación: id presente
        if (idParam == null || idParam.trim().isEmpty()) {
            // Colocar un mensaje de error en sesión para mostrar en la vista
            request.getSession().setAttribute("mensajeError", "ID de cliente no proporcionado.");
            response.sendRedirect("listarClientes");
            return;
        }

        int id;
        try {
            // Validación: id numérico
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException ex) {
            // Si no es un número válido, informar al usuario
            request.getSession().setAttribute("mensajeError", "ID de cliente inválido.");
            response.sendRedirect("listarClientes");
            return;
        }

        // Llamar al DAO para eliminar
        ClienteDAO dao = new ClienteDAO();
        boolean eliminado = dao.eliminar(id);

        // Preparar mensaje de resultado según éxito o fallo
        if (eliminado) {
            request.getSession().setAttribute("mensaje", "Cliente eliminado correctamente.");
        } else {
            request.getSession().setAttribute("mensajeError", "No se pudo eliminar el cliente. Ver logs.");
        }

        // Redirigir al listado (PRG pattern para evitar reposts)
        response.sendRedirect("listarClientes");
    }
}
