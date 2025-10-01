/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.transportest;

/**
 *
 * @author ferlo
 */
public class Camion extends Vehiculo{
    private double Capacidadcarga;
    private int ejes;
    
    public Camion(String brand, String model, int year, double Maxspeed, double Capacidadcarga, int ejes){
        super(brand, model, year, Maxspeed);
        this.Capacidadcarga = Capacidadcarga;
        this.ejes = ejes;
    }
    
    public void cargarMercancia(){
        System.out.println(super.toString() + " Capacidad de Carga = " + this.Capacidadcarga + " Numero de ejes = " + this.ejes + " Carga la mercancia");
    }
    
    public void descargarmercancia(){
        System.out.println(super.toString() + " Capacidad de Carga = " + this.Capacidadcarga + " Numero de ejes = " + this.ejes + " Desarga la mercancia");
        
    }
    
}
