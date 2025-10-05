<?php
try {
    
    $wsdl = "http://localhost:8080/ServicioWev_SOAP/WSOperaciones?WSDL";

    
    $client = new SoapClient($wsdl);

   
    $loginResponse = $client->Login([
        "username" => "Diego",
        "password" => "Diego1997"
    ]);

    if ($loginResponse->return) {
        echo "Credenciales Correctas<br>";
    } else {
        echo "Credenciales Incorrectas<br>";
    }

    
    $pagoResponse = $client->ProcesarPAgo([
        "total" => 5000,
        "pago"  => 10000
    ]);

    echo "Resultado del pago: " . $pagoResponse->return . "<br>";

} catch (SoapFault $e) {
    echo "Error: " . $e->getMessage();
}
?>