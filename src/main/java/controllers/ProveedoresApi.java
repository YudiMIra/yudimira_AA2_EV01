package controllers;

import com.google.gson.Gson;
import dao.ProveedorDAO;
import models.Proveedor;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/proveedores")
public class ProveedoresApi extends HttpServlet {

    private ProveedorDAO proveedorDAO = new ProveedorDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        try {
            List<Proveedor> lista = proveedorDAO.getAllProveedores();
            String json = gson.toJson(lista);

            resp.setContentType("application/json");
            resp.getWriter().write(json);

        } catch (Exception e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"error\":\"No se pudo obtener la lista de proveedores\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        try {
            BufferedReader reader = req.getReader();
            Proveedor proveedor = gson.fromJson(reader, Proveedor.class);

            proveedorDAO.insertProveedor(proveedor);

            resp.setContentType("application/json");
            resp.getWriter().write("{\"mensaje\":\"Proveedor creado correctamente\"}");

        } catch (Exception e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"error\":\"No se pudo crear el proveedor\"}");
        }
    }
}
