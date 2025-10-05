/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Test;

import ws.WSOperaciones;
import ws.WSOperaciones_Service;

/**
 *
 * @author diego
 */
public class TestOperacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       // Crear Cliente
        WSOperaciones_Service servicio = new WSOperaciones_Service();
        WSOperaciones cliente = servicio.getWSOperacionesPort();
        
        //Utilizar Metodos
        //1.-Login
        if(cliente.login("Diego", "Diego1997")){
            System.out.println("Credencuales Correctas");
        }else{
            System.out.println("Credenciales incorrectas");
        }

        //-.Pago
        System.out.println(cliente.procesarPAgo(5000, 10000));
    }
    
}
