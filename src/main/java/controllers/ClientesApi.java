package controllers;

import com.google.gson.Gson;
import dao.ClienteDAO;
import models.Cliente;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/clientes")
public class ClientesApi extends HttpServlet {

    private ClienteDAO clienteDAO = new ClienteDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        List<Cliente> lista = clienteDAO.getAllClientes();
        String json = gson.toJson(lista);

        resp.setContentType("application/json");
        resp.getWriter().write(json);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        BufferedReader reader = req.getReader();
        Cliente cliente = gson.fromJson(reader, Cliente.class);

        clienteDAO.insertCliente(cliente);

        resp.setContentType("application/json");
        resp.getWriter().write("{\"mensaje\":\"Cliente creado exitosamente\"}");
    }
    
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        try {
            // Obtener ID desde la URL: /ClientesApi?id=5
            String idParam = request.getParameter("id");

            if (idParam == null || idParam.isEmpty()) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"error\":\"Falta el parámetro id\"}");
                return;
            }

            int id = Integer.parseInt(idParam);

            ClienteDAO clienteDAO = new ClienteDAO();

            boolean eliminado = clienteDAO.eliminar(id);

            if (eliminado) {
                response.setStatus(HttpServletResponse.SC_OK);
                out.print("{\"mensaje\":\"Cliente eliminado correctamente\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{\"error\":\"No existe cliente con ese ID\"}");
            }

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\":\"Error al eliminar: " + e.getMessage() + "\"}");
        }
    }
}
