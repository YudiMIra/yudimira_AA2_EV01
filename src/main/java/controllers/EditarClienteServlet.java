package controllers;

import dao.ClienteDAO;
import models.Cliente;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.BufferedReader;
import java.io.IOException;

import com.google.gson.Gson;


public class EditarClienteServlet extends HttpServlet {

    private ClienteDAO dao = new ClienteDAO();
    private Gson gson = new Gson();

    // GET sigue igual, para JSP
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Cliente cliente = dao.obtenerPorId(id);

        request.setAttribute("cliente", cliente);
        request.getRequestDispatcher("editarCliente.jsp").forward(request, response);
    }

    // POST sigue igual, form-urlencoded
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String telefono = request.getParameter("telefono");

        Cliente c = new Cliente(id, nombre, correo, telefono);
        boolean actualizado = dao.actualizar(c);

        if (actualizado) {
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("Cliente actualizado correctamente");
        } else {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "No se pudo actualizar el cliente");
        }
    }
    
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        ClienteDAO dao = new ClienteDAO();
        boolean eliminado = dao.eliminar(id);

        if (eliminado) {
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("Cliente eliminado");
        } else {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "No se pudo eliminar el cliente");
        }
    }
}

   
