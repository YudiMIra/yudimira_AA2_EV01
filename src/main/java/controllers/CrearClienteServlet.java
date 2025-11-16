package controllers;

import dao.ClienteDAO;
import models.Cliente;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.IOException;

/**
 * Servlet encargado de registrar un nuevo cliente.
 * Recibe los datos desde el formulario y los envía al DAO.
 *
 * Autor: Yudi Mira
 */

public class CrearClienteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener valores enviados desde el formulario
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String telefono = request.getParameter("telefono");

        // Validación mínima
        if (nombre == null || nombre.trim().isEmpty()) {
            request.setAttribute("error", "El nombre es obligatorio");
            request.getRequestDispatcher("formularioCliente.jsp").forward(request, response);
            return;
        }

        Cliente cliente = new Cliente(nombre, correo, telefono);

        ClienteDAO dao = new ClienteDAO();
        dao.guardar(cliente);

        // Mensaje para mostrar en la vista
        request.getSession().setAttribute("mensaje", "Cliente registrado correctamente");

        response.sendRedirect("listarClientes");
    }
}
