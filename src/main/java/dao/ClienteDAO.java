package dao;

import models.Cliente;
import utils.DbUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de Cliente.
 * Se encarga de realizar todas las operaciones CRUD contra la base de datos.
 * Cumple con el estándar MVC solicitado en el proyecto.
 *
 * Autor: Yudi Mira
 */
public class ClienteDAO {

    /**
     * Obtiene todos los clientes almacenados en la base de datos.
     *
     * @return lista de clientes
     */
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono")
                );
                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println("ERROR listando clientes: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Guarda un nuevo cliente en la base de datos.
     *
     * @param c cliente a guardar
     * @return true si se guarda correctamente
     */
    public boolean guardar(Cliente c) {
        String sql = "INSERT INTO clientes (nombre, correo, telefono) VALUES (?, ?, ?)";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getNombre());
            stmt.setString(2, c.getCorreo());
            stmt.setString(3, c.getTelefono());
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("ERROR guardando cliente: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene un cliente según su ID.
     *
     * @param id identificador del cliente
     * @return Cliente encontrado o null
     */
    public Cliente obtenerPorId(int id) {
        Cliente cliente = null;
        String sql = "SELECT * FROM clientes WHERE id=?";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                cliente = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono")
                );
            }

        } catch (SQLException e) {
            System.out.println("ERROR obteniendo cliente: " + e.getMessage());
        }

        return cliente;
    }

    /**
     * Actualiza un cliente existente.
     *
     * @param c cliente modificado
     * @return true si se actualiza correctamente
     */
    public boolean actualizar(Cliente c) {
        String sql = "UPDATE clientes SET nombre=?, correo=?, telefono=? WHERE id=?";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getNombre());
            stmt.setString(2, c.getCorreo());
            stmt.setString(3, c.getTelefono());
            stmt.setInt(4, c.getId());
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("ERROR actualizando cliente: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un cliente según su ID.
     *
     * @param id identificador
     * @return true si se elimina correctamente
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM clientes WHERE id=?";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("ERROR eliminando cliente: " + e.getMessage());
            return false;
        }
    }
}
