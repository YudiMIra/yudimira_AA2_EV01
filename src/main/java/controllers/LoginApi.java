package controllers;

import com.google.gson.Gson;
import dao.UsuarioDAO;
import models.Usuario;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.BufferedReader;
import java.io.IOException;

@WebServlet("/api/login")
public class LoginApi extends HttpServlet {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        BufferedReader reader = req.getReader();
        Usuario datos = gson.fromJson(reader, Usuario.class);

        Usuario u = usuarioDAO.login(datos.getUsername(), datos.getPassword());

        resp.setContentType("application/json");

        if (u != null) {
            resp.getWriter().write(
                "{\"mensaje\":\"ok\",\"fullname\":\"" + u.getFullname() + "\",\"role\":\"" + u.getRole() + "\"}"
            );
        } else {
            resp.setStatus(401);
            resp.getWriter().write("{\"error\":\"Credenciales incorrectas\"}");
        }
    }
}
