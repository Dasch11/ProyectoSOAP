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
@WebService(serviceName = "WSOperaciones")
public class WSOperaciones {

    /**
     * Web service operation
     */
    @WebMethod(operationName = "Login")
    public Boolean Login(@WebParam(name = "usuario") String usuario, @WebParam(name = "contrasena") String contrasena) {
        
        if(usuario.equals("Diego") && contrasena.equals("Diego1997")){
            return true;
        }else{
            return false;
        }
    }

    /**
     * Web service operation
     */
    @WebMethod(operationName = "ProcesarPAgo")
    public int ProcesarPAgo(@WebParam(name = "total") int total, @WebParam(name = "pago") int pago) {
      
        if(pago>=total){
            //retornar vuelto
            return pago-total;
        }else{
            return -1;
        }
    }

  
    
}
