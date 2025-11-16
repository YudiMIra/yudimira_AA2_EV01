package controllers;

import dao.ClienteDAO;
import models.Cliente;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.IOException;

/**
 * Carga los datos de un cliente específico para poder editarlos.
 *
 * Autor: Yudi Mira
 */

public class EditarClienteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        ClienteDAO dao = new ClienteDAO();

        Cliente cliente = dao.obtenerPorId(id);

        request.setAttribute("cliente", cliente);

        request.getRequestDispatcher("editarCliente.jsp").forward(request, response);
    }
}
