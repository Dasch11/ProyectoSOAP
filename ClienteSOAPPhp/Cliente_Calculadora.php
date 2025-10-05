<?php
try {
    $wsdl = "http://localhost:8080/ServicioWev_SOAP/WSCalculadora?WSDL";
    $client = new SoapClient($wsdl);

    echo "Suma 5 + 3 = " . $client->Sumar(["a" => 5, "b" => 3])->return . "<br>";
    echo "Resta 10 - 4 = " . $client->Restar(["a" => 10, "b" => 4])->return . "<br>";
    echo "Multiplicación 6 * 7 = " . $client->Multiplicar(["a" => 6, "b" => 7])->return . "<br>";
    echo "División 20 / 5 = " . $client->Dividir(["a" => 20, "b" => 5])->return . "<br>";

} catch (SoapFault $e) {
    echo "Error: " . $e->getMessage();
}
?>