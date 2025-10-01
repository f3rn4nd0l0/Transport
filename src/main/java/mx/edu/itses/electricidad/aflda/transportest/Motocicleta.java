/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.transportest;

/**
 *
 * @author ferlo
 */
public class Motocicleta extends Vehiculo{
    private double displacement;
    private boolean baul;
    
    public Motocicleta(String brand, String model, int year, double Maxspeed, double displacement, boolean baul){
        super(brand, model, year, Maxspeed);
        this.displacement = displacement;
        this.baul = baul;
    }
    
    
    public void hacercaballito(){
        System.out.println(super.toString() + " Displacement = " + this.displacement + "Baul abierto? = " + this.baul + " Hace caballitos");
        
    }
    
    public void plegarManillar(){
        System.out.println(super.toString() + " Displacement = " + this.displacement + "Baul abierto? = " + this.baul + " Plega las manillas");
    }
}
