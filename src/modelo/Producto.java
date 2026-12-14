
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ADMINISTRADOR
 */
public abstract class Producto implements java.io.Serializable{
    
    public abstract boolean tieneStockBajo();
    
    
    protected String nombre;
    protected double precio;
    protected int stock;
    
    //Bob
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    //
    public void setStock(int stock) {
        if (stock < 0) {
            this.stock = 0;
        } else
        {
            this.stock = stock;
        }
        
    }
    
    //
    public void setPrecio(double precio){
        if (precio <0) {
            this.precio = 0;
        } else {
            this.precio = precio;
        }
    }
    
    //
    public void setNombre(String nombre){
        if (nombre == null || nombre.isEmpty()) {
            this.nombre = "";
        } else {
            this.nombre = nombre;
           }
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }
    
    
    /////////////////////////////////////////////////
    public boolean venderUnidades(int cantidad){
        if (cantidad <= stock) {
            stock-= cantidad;
            return true;
        } else {
            return false;
        }
    }
    
    public String generarCupon(int cantidadVendida){


        if (cantidadVendida > 3) {
            int numero = (int) (Math.random() * 10000);
            String codigoCupon = "PROMO" + numero;
            return codigoCupon;
        } else {
            return "";
        }

    }
    
}
