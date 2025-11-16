package controllers;

import dao.ClienteDAO;
import models.Cliente;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.IOException;

/**
 * Actualiza la información de un cliente previamente registrado.
 *
 * Autor: Yudi Mira
 */

public class ActualizarClienteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String telefono = request.getParameter("telefono");

        Cliente cliente = new Cliente(id, nombre, correo, telefono);

        ClienteDAO dao = new ClienteDAO();
        dao.actualizar(cliente);

        request.getSession().setAttribute("mensaje", "Cliente actualizado correctamente");

        response.sendRedirect("listarClientes");
    }
}
