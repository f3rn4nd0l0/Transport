/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.transportest;

/**
 *
 * @author ferlo
 */
public class Autobus extends Vehiculo{
    private int pasajeros;
    private boolean Aireacondicionado;
    
    
    
    public Autobus(String brand, String model, int year, double Maxspeed, int pasajeros, boolean Aireacondicionado){
        super(brand, model, year, Maxspeed);
        this.pasajeros = pasajeros;
        this.Aireacondicionado = Aireacondicionado;
    }
    
    public void Abrirpuertas(){
        System.out.println(super.toString() + " Cantidad de pasajeros = " + this.pasajeros + " Aire acondicionado = " + this.Aireacondicionado + "Abre las puertas");
    }
    
    public void cobrarpasaje(){
            System.out.println(super.toString() + " Cantidad de pasajeros = " + this.pasajeros + " Aire acondicionado = " + this.Aireacondicionado + " El camionero cobra el pasaje ");
        
    }
    
}
