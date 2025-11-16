package dao;

import models.Cliente;
import utils.DbUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // -----------------------------
    // Métodos usados por tu API
    // -----------------------------

    // API → clienteDAO.getAllClientes();
    public List<Cliente> getAllClientes() {
        return listar();
    }

    // API → clienteDAO.insertCliente(cliente);
    public boolean insertCliente(Cliente c) {
        return guardar(c);
    }

    // -----------------------------
    // Métodos originales del DAO
    // -----------------------------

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
