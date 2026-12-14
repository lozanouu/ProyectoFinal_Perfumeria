/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ADMINISTRADOR
 */
public class ProductoCuidado extends Producto {
    
    protected String presentacion;
    
    //Bob
    public ProductoCuidado(String nombre, double precio, int stock, String presentacion){
        super(nombre, precio, stock);
        this.presentacion = presentacion;
        
    }

    @Override
    public boolean tieneStockBajo() {
        if (stock < 5) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String generarCupon(int cantidadVendida) {
        return "";
    }
}
