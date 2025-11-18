package models;

import java.util.List;

public class InformeVenta {

    private int totalVentas;
    private double totalDinero;
    private List<ResumenVenta> detalle;

    public InformeVenta(int totalVentas, double totalDinero, List<ResumenVenta> detalle) {
        this.totalVentas = totalVentas;
        this.totalDinero = totalDinero;
        this.detalle = detalle;
    }

    public int getTotalVentas() {
        return totalVentas;
    }

    public double getTotalDinero() {
        return totalDinero;
    }

    public List<ResumenVenta> getDetalle() {
        return detalle;
    }
}
