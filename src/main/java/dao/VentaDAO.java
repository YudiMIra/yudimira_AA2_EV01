package dao;

import models.Venta;
import models.ItemVenta;
import utils.DbUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO {

    // Listar todas las ventas
    public List<Venta> getAllVentas() {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT * FROM ventas";
        try (Connection con = DbUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Venta venta = new Venta();
                venta.setId(rs.getInt("id"));
                venta.setFecha(rs.getTimestamp("fecha"));
                venta.setClienteId(rs.getInt("cliente_id"));
                venta.setUsuarioId(rs.getInt("usuario_id"));
                // Podrías cargar los items si quieres
                lista.add(venta);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Obtener una venta por ID
    public Venta getVentaById(int id) {
        Venta venta = null;
        String sql = "SELECT * FROM ventas WHERE id = ?";
        try (Connection con = DbUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    venta = new Venta();
                    venta.setId(rs.getInt("id"));
                    venta.setFecha(rs.getTimestamp("fecha"));
                    venta.setClienteId(rs.getInt("cliente_id"));
                    venta.setUsuarioId(rs.getInt("usuario_id"));
                    // Cargar items de la venta
                    venta.setItems(getItemsByVentaId(id));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return venta;
    }

    // Insertar una venta con sus items
    public boolean insertVenta(Venta venta) {
        String sqlVenta = "INSERT INTO ventas(cliente_id, usuario_id) VALUES (?, ?)";
        String sqlItem = "INSERT INTO venta_items(venta_id, producto_id, cantidad, precio) VALUES (?, ?, ?, ?)";

        try (Connection con = DbUtil.getConnection()) {
            con.setAutoCommit(false);

            // Insertar venta
            try (PreparedStatement ps = con.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, venta.getClienteId());
                ps.setInt(2, venta.getUsuarioId());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int ventaId = rs.getInt(1);

                        // Insertar items
                        try (PreparedStatement psItem = con.prepareStatement(sqlItem)) {
                            for (ItemVenta item : venta.getItems()) {
                                psItem.setInt(1, ventaId);
                                psItem.setInt(2, item.getProductoId());
                                psItem.setInt(3, item.getCantidad());
                                psItem.setDouble(4, item.getPrecio());
                                psItem.addBatch();
                            }
                            psItem.executeBatch();
                        }
                    }
                }
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Obtener los items de una venta
    private List<ItemVenta> getItemsByVentaId(int ventaId) {
        List<ItemVenta> items = new ArrayList<>();
        String sql = "SELECT * FROM venta_items WHERE venta_id = ?";
        try (Connection con = DbUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, ventaId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ItemVenta item = new ItemVenta();
                    item.setId(rs.getInt("id"));
                    item.setVentaId(rs.getInt("venta_id"));
                    item.setProductoId(rs.getInt("producto_id"));
                    item.setCantidad(rs.getInt("cantidad"));
                    item.setPrecio(rs.getDouble("precio"));
                    items.add(item);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }
}
