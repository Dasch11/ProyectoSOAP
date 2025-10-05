<?php
try {
   
    $wsdl = "http://localhost:8080/ServicioWev_SOAP/WSConversionUnidades?WSDL";

    
    $client = new SoapClient($wsdl);

    
    echo "20°C en Fahrenheit = " . $client->Celsius_a_Fahrenheiit(["celsius" => 20])->return . "<br>";
    echo "68°F en Celsius = " . $client->Fahrenheit_a_Celsius(["fahrenheit" => 68])->return . "<br>";
    echo "10 km en millas = " . $client->Km_a_Millas(["kilometros" => 10])->return . "<br>";
    echo "6.2 millas en km = " . $client->Millas_a_Km(["millas" => 6.2])->return . "<br>";

} catch (SoapFault $e) {
    echo "Error: " . $e->getMessage();
}
?>