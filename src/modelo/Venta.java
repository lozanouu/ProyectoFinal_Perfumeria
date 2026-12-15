/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ADMINISTRADOR
 */
public class Venta implements java.io.Serializable {

    private static int contador = 0;

    private String id;
    private String productoId;
    private String productoNombre;
    private int cantidad;
    private double total;
    private String cupon;
    private String cuponUsado;
    private String fecha;

    public Venta(String productoId, String productoNombre, int cantidad, double total, String cupon, String cuponUsado) {
        contador++;
        this.id = String.format("V%07d", contador);
        this.productoId = productoId;
        this.productoNombre = productoNombre;
        this.cantidad = cantidad;
        this.total = total;
        this.cupon = cupon;
        this.cuponUsado = cuponUsado;
        this.fecha = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date());
    }

    // Recalcula el contador a partir de las ventas cargadas desde archivo,
    // para que los nuevos ID de venta sigan la numeración y no se repitan.
    public static void sincronizarContador(java.util.List<Venta> lista) {
        for (Venta v : lista) {
            try {
                int numero = Integer.parseInt(v.id.substring(1));
                if (numero > contador) {
                    contador = numero;
                }
            } catch (NumberFormatException | NullPointerException e) {
                // venta sin id válido: se ignora
            }
        }
    }

    public String getId() {
        return id;
    }

    public String getProductoId() {
        return productoId;
    }

    public String getProductoNombre() {
        return productoNombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getTotal() {
        return total;
    }

    public String getCupon() {
        return cupon;
    }

    public String getCuponUsado() {
        return cuponUsado;
    }

    public String getFecha() {
        return fecha;
    }
}
