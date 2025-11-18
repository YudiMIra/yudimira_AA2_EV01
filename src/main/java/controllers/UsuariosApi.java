package controllers;

import com.google.gson.Gson;
import dao.UsuarioDAO;
import models.Usuario;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/usuarios")
public class UsuariosApi extends HttpServlet {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        resp.setContentType("application/json");

        try {
            String idParam = req.getParameter("id");

            if (idParam != null) {
                // GET usuario por ID
                int id = Integer.parseInt(idParam);
                Usuario u = usuarioDAO.getUsuarioById(id);

                if (u != null) {
                    resp.getWriter().write(gson.toJson(u));
                } else {
                    resp.setStatus(404);
                    resp.getWriter().write("{\"error\":\"Usuario no encontrado\"}");
                }

            } else {
                // GET todos los usuarios
                List<Usuario> lista = usuarioDAO.getAllUsuarios();
                resp.getWriter().write(gson.toJson(lista));
            }

        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        resp.setContentType("application/json");

        try {
            BufferedReader reader = req.getReader();
            Usuario u = gson.fromJson(reader, Usuario.class);

            boolean ok = usuarioDAO.insertUsuario(u);

            if (ok) {
                resp.getWriter().write("{\"mensaje\":\"Usuario creado correctamente\"}");
            } else {
                resp.setStatus(500);
                resp.getWriter().write("{\"error\":\"No se pudo crear el usuario\"}");
            }

        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        resp.setContentType("application/json");

        try {
            String idParam = req.getParameter("id");

            if (idParam == null) {
                resp.setStatus(400);
                resp.getWriter().write("{\"error\":\"Debe enviar el ID\"}");
                return;
            }

            int id = Integer.parseInt(idParam);

            boolean ok = usuarioDAO.deleteUsuario(id);

            if (ok) {
                resp.getWriter().write("{\"mensaje\":\"Usuario eliminado\"}");
            } else {
                resp.setStatus(404);
                resp.getWriter().write("{\"error\":\"Usuario no encontrado\"}");
            }

        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
