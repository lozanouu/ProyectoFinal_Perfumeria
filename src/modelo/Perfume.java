/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ADMINISTRADOR
 */
public class Perfume extends Producto {
    //attrib
    protected int mililitros;
    protected String concentracion;
    
    public Perfume(String nombre, double precio, int stock, int mililitros, String concentracion){
        super(nombre, precio, stock);
        this.mililitros = mililitros;
        this.concentracion =concentracion;
    }
    
    @Override
    public boolean tieneStockBajo(){
        if (stock < 10) {
            return true;
        } else {
            return false;
        }
    }
}
