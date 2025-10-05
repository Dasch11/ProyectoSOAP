/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Test;

import ws.WSCalculadora;
import ws.WSCalculadora_Service;



/**
 *
 * @author diego
 */
public class TestCalculadora {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Crear el cliente a partir del servicio
        WSCalculadora_Service servicio = new WSCalculadora_Service();
        WSCalculadora resultado = servicio.getWSCalculadoraPort();

        // Usar los métodos
        System.out.println("Suma 5 + 3 = " + resultado.sumar(5, 3));
        System.out.println("Resta 10 - 4 = " + resultado.restar(10, 4));
        System.out.println("Multiplicación 6 * 7 = " + resultado.multiplicar(6, 7));
        System.out.println("División 20 / 5 = " + resultado.dividir(20, 5));
        
        
    }
    
}
