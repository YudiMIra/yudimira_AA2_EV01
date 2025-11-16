package controllers;

import com.google.gson.Gson;
import dao.ClienteDAO;
import models.Cliente;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
}
