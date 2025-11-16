package controllers;

import dao.ClienteDAO;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

/**
 * Servlet encargado de listar todos los clientes.
 * Envía la lista al JSP correspondiente.
 *
 * Autor: Yudi Mira
 */

public class ListarClientesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ClienteDAO dao = new ClienteDAO();

        // Enviar lista al JSP
        request.setAttribute("listaClientes", dao.listar());

        request.getRequestDispatcher("clientes.jsp").forward(request, response);
    }
}
