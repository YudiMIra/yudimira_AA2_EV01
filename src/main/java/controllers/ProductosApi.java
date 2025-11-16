package controllers;

import com.google.gson.Gson;
import dao.ProductoDAO;
import models.Producto;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/productos")
public class ProductosApi extends HttpServlet {

    private ProductoDAO productoDAO = new ProductoDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json");

        try {
            List<Producto> lista = productoDAO.listar();
            String json = gson.toJson(lista);
            resp.getWriter().write(json);

        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json");

        try {
            BufferedReader reader = req.getReader();
            Producto producto = gson.fromJson(reader, Producto.class);

            productoDAO.insertar(producto);

            resp.getWriter().write("{\"mensaje\":\"Producto creado correctamente\"}");

        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
