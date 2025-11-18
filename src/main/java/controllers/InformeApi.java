package controllers;

import com.google.gson.Gson;
import dao.InformeDAO;
import models.InformeVenta;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/informes")
public class InformeApi extends HttpServlet {

    private InformeDAO informeDAO = new InformeDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        resp.setContentType("application/json");

        try {
            String inicio = req.getParameter("inicio");
            String fin = req.getParameter("fin");

            if (inicio == null || fin == null) {
                resp.setStatus(400);
                resp.getWriter().write("{\"error\":\"Debe enviar los parámetros 'inicio' y 'fin'\"}");
                return;
            }

            InformeVenta informe = informeDAO.obtenerInforme(inicio, fin);

            String json = gson.toJson(informe);
            resp.getWriter().write(json);

        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
