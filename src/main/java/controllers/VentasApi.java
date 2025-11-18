package controllers;

import com.google.gson.Gson;
import dao.VentaDAO;
import models.Venta;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/ventas")
public class VentasApi extends HttpServlet {

    private VentaDAO ventaDAO = new VentaDAO();
    private Gson gson = new Gson();

    // Obtener todas las ventas o una por ID
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            String idParam = req.getParameter("id");
            resp.setContentType("application/json");

            if (idParam != null) {
                // Obtener venta por ID
                int id = Integer.parseInt(idParam);
                Venta venta = ventaDAO.getVentaById(id);
                if (venta != null) {
                    resp.getWriter().write(gson.toJson(venta));
                } else {
                    resp.setStatus(404);
                    resp.getWriter().write("{\"error\":\"Venta no encontrada\"}");
                }
            } else {
                // Listar todas las ventas
                List<Venta> lista = ventaDAO.getAllVentas();
                resp.getWriter().write(gson.toJson(lista));
            }

        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    // Crear nueva venta
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            BufferedReader reader = req.getReader();
            Venta venta = gson.fromJson(reader, Venta.class);

            if (venta.getItems() == null || venta.getItems().isEmpty()) {
                resp.setStatus(400);
                resp.getWriter().write("{\"error\":\"La venta debe tener al menos un item\"}");
                return;
            }

            // Registrar la venta
            boolean exito = ventaDAO.insertVenta(venta);

            resp.setContentType("application/json");
            if (exito) {
                resp.getWriter().write("{\"mensaje\":\"Venta creada correctamente\"}");
            } else {
                resp.setStatus(500);
                resp.getWriter().write("{\"error\":\"No se pudo registrar la venta\"}");
            }

        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
