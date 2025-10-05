from zeep import Client

wsdl = "http://localhost:8080/ServicioWev_SOAP/WSOperaciones?WSDL"


client = Client(wsdl=wsdl)


if client.service.Login("Diego", "Alex2000"):
    print("Credenciales Correctas")
else:
    print("Credenciales Incorrectas")


resultado = client.service.ProcesarPAgo(250, 500)
print("Resultado del pago:", resultado)