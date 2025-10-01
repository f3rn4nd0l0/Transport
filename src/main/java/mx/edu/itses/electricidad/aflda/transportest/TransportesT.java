/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.transportest;

/**
 *
 * @author ferlo
 */
public class TransportesT {

    public static void main(String[] args) {
        

        Automovil a = new Automovil(" Ford", " GT", 2020, 348.0, 4, "Gasolina");
        a.abrirMetalero();
        a.Climatizador();
        
        Motocicleta m = new Motocicleta( " Brixton", " Crossfire", 2018, 120.0, 486.0, false);
        m.hacercaballito();
        m.plegarManillar();
        
        
        Camion c = new Camion(" MAN", "volvo", 2017, 80.0, 3500.0, 3);
        c.cargarMercancia();
        c.descargarmercancia();
        
        Autobus at = new Autobus(" Scania", " Neoplan", 2016, 80.0, 37, true);
        at.Abrirpuertas();
        at.cobrarpasaje();
        
        
    }
}
