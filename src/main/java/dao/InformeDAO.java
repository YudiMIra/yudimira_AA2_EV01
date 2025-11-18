package dao;

import utils.DbUtil;
import models.InformeVenta;
import models.ResumenVenta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class InformeDAO {

    // Obtener informe completo entre dos fechas
    public InformeVenta obtenerInforme(String inicio, String fin) {
        String sqlConteo = "SELECT COUNT(*) AS totalVentas, " +
                "IFNULL(SUM(vi.cantidad * vi.precio), 0) AS totalDinero " +
                "FROM ventas v " +
                "LEFT JOIN venta_items vi ON v.id = vi.venta_id " +
                "WHERE DATE(v.fecha) BETWEEN ? AND ?";

        String sqlDetalle = "SELECT v.id AS ventaId, c.nombre AS cliente, v.fecha, " +
                "SUM(vi.cantidad * vi.precio) AS total " +
                "FROM ventas v " +
                "JOIN clientes c ON v.cliente_id = c.id " +
                "JOIN venta_items vi ON v.id = vi.venta_id " +
                "WHERE DATE(v.fecha) BETWEEN ? AND ? " +
                "GROUP BY v.id, c.nombre, v.fecha " +
                "ORDER BY v.fecha ASC";

        try (Connection conn = DbUtil.getConnection()) {

            // ---- CONSULTA 1: Totales ----
            int totalVentas = 0;
            double totalDinero = 0;

            try (PreparedStatement ps = conn.prepareStatement(sqlConteo)) {
                ps.setString(1, inicio);
                ps.setString(2, fin);

                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    totalVentas = rs.getInt("totalVentas");
                    totalDinero = rs.getDouble("totalDinero");
                }
            }

            // ---- CONSULTA 2: Detalle ----
            List<ResumenVenta> detalle = new ArrayList<>();

            try (PreparedStatement ps = conn.prepareStatement(sqlDetalle)) {
                ps.setString(1, inicio);
                ps.setString(2, fin);

                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    detalle.add(new ResumenVenta(
                            rs.getInt("ventaId"),
                            rs.getString("cliente"),
                            rs.getString("fecha"),
                            rs.getDouble("total")
                    ));
                }
            }

            return new InformeVenta(totalVentas, totalDinero, detalle);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
