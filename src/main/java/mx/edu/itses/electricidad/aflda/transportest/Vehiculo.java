/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.transportest;

/**
 *
 * @author ferlo
 */
public class Vehiculo {
    private String brand;
    private String model;
    private int year;
    private double Maxspeed;

    public Vehiculo(String brand, String model, int year, double Maxspeed) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.Maxspeed = Maxspeed;
    }
    
    public void accelerate(){
        System.out.println(this.brand + "" + this.model + " esta acelerando");
    }
    
    public void stop(){
        System.out.println(this.brand + "" + this.model + " esta frenando");
    }
    
    @Override 
    public String toString(){
        return "brand = " + brand + ", model = " + model + ", year = " + year + ", maxSpeed = " + Maxspeed;
    }
}
