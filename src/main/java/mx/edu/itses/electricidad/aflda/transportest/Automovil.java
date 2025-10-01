/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.transportest;

/**
 *
 * @author ferlo
 */
public class Automovil extends Vehiculo{
    
    private int NumerodePuertas;
    private String TipodeCombustible;
    
    
    public Automovil(String brand, String model, int year, double Maxspeed, int NumerodePuertas, String TipodeCombustible){
        
        super(brand, model, year, Maxspeed);

        
        this.NumerodePuertas = NumerodePuertas;
        this.TipodeCombustible = TipodeCombustible;
    }
    
    
        
    public void abrirMetalero(){
        System.out.println(super.toString() +" Tipo de combustible = " + this.TipodeCombustible +" Puertas = " + this.NumerodePuertas  + ", Abre el maletero");
        
    }
    
    public void Climatizador(){
        System.out.println(super.toString() + " Tipo de combustible = " + this.TipodeCombustible + " Puertas = " + this.NumerodePuertas  +  ", Empieza a encender el clima");
    }

}
