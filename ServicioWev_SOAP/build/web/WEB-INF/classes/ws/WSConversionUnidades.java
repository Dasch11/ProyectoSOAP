/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ws;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;

/**
 *
 * @author diego
 */
@WebService(serviceName = "WSConversionUnidades")
public class WSConversionUnidades {

    /**
     * This is a sample web service operation
     */
    @WebMethod(operationName = "Celsius_a_Fahrenheiit")     
    public double celsiusAFahrenheit(@WebParam(name = "celsius") double celsius) {
        return (celsius * 9/5) + 32;
    }

    @WebMethod(operationName = "Fahrenheit_a_Celsius")
    public double fahrenheitACelsius(@WebParam(name = "fahrenheit") double fahrenheit) {
        return (fahrenheit - 32) * 5/9;
    }

    @WebMethod(operationName = "Km_a_Millas")
    public double kmAMillas(@WebParam(name = "kilometros") double km) {
        return km * 0.621371;
    }

    @WebMethod(operationName = "Millas_a_Km")
    public double millasAKm(@WebParam(name = "millas") double millas) {
        return millas / 0.621371;
    }

}
