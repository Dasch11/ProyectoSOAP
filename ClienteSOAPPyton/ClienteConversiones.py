from zeep import Client

wsdl = "http://localhost:8080/ServicioWev_SOAP/WSConversionUnidades?WSDL"
client = Client(wsdl=wsdl)

print("20°C en Fahrenheit =", client.service.Celsius_a_Fahrenheiit(20))
print("68°F en Celsius =", client.service.Fahrenheit_a_Celsius(68))
print("10 km en millas =", client.service.Km_a_Millas(10))
print("6.2 millas en km =", client.service.Millas_a_Km(6.2))
