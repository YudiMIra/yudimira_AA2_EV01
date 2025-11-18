package models;

public class ResumenVenta {

    private int ventaId;
    private String cliente;
    private String fecha;
    private double total;

    public ResumenVenta(int ventaId, String cliente, String fecha, double total) {
        this.ventaId = ventaId;
        this.cliente = cliente;
        this.fecha = fecha;
        this.total = total;
    }

    public int getVentaId() {
        return ventaId;
    }

    public String getCliente() {
        return cliente;
    }

    public String getFecha() {
        return fecha;
    }

    public double getTotal() {
        return total;
    }
}
