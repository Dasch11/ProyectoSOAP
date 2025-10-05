from zeep import Client

# URL del WSDL generado por tu servicio en Java
wsdl = "http://localhost:8080/ServicioWev_SOAP/WSCalculadora?WSDL"

# Crear cliente SOAP
client = Client(wsdl=wsdl)

# Probar operaciones
print("Suma 5 + 3 =", client.service.Sumar(5, 3))
print("Resta 10 - 4 =", client.service.Restar(10, 4))
print("Multiplicación 6 * 7 =", client.service.Multiplicar(6, 7))
print("División 20 / 5 =", client.service.Dividir(20, 5))