/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Test;

import ws.WSConversionUnidades;
import ws.WSConversionUnidades_Service;

/**
 *
 * @author diego
 */
public class TestConversion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Crear el cliente a partir del servicio
        WSConversionUnidades_Service servicio = new WSConversionUnidades_Service();
        WSConversionUnidades conversion = servicio.getWSConversionUnidadesPort();

        // Usar los métodos
        System.out.println("20°C en Fahrenheit: " + conversion.celsiusAFahrenheiit(20));
        System.out.println("68°F en Celsius: " + conversion.fahrenheitACelsius(68));
        System.out.println("10 km en millas: " + conversion.kmAMillas(10));
        System.out.println("6.2 millas en km: " + conversion.millasAKm(6.2));
    }

   
    
}
