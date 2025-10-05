
package ws;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the ws package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _Login_QNAME = new QName("http://ws/", "Login");
    private final static QName _LoginResponse_QNAME = new QName("http://ws/", "LoginResponse");
    private final static QName _ProcesarPAgo_QNAME = new QName("http://ws/", "ProcesarPAgo");
    private final static QName _ProcesarPAgoResponse_QNAME = new QName("http://ws/", "ProcesarPAgoResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: ws
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Login }
     * 
     */
    public Login createLogin() {
        return new Login();
    }

    /**
     * Create an instance of {@link LoginResponse }
     * 
     */
    public LoginResponse createLoginResponse() {
        return new LoginResponse();
    }

    /**
     * Create an instance of {@link ProcesarPAgo }
     * 
     */
    public ProcesarPAgo createProcesarPAgo() {
        return new ProcesarPAgo();
    }

    /**
     * Create an instance of {@link ProcesarPAgoResponse }
     * 
     */
    public ProcesarPAgoResponse createProcesarPAgoResponse() {
        return new ProcesarPAgoResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Login }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "Login")
    public JAXBElement<Login> createLogin(Login value) {
        return new JAXBElement<Login>(_Login_QNAME, Login.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LoginResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "LoginResponse")
    public JAXBElement<LoginResponse> createLoginResponse(LoginResponse value) {
        return new JAXBElement<LoginResponse>(_LoginResponse_QNAME, LoginResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ProcesarPAgo }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "ProcesarPAgo")
    public JAXBElement<ProcesarPAgo> createProcesarPAgo(ProcesarPAgo value) {
        return new JAXBElement<ProcesarPAgo>(_ProcesarPAgo_QNAME, ProcesarPAgo.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ProcesarPAgoResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "ProcesarPAgoResponse")
    public JAXBElement<ProcesarPAgoResponse> createProcesarPAgoResponse(ProcesarPAgoResponse value) {
        return new JAXBElement<ProcesarPAgoResponse>(_ProcesarPAgoResponse_QNAME, ProcesarPAgoResponse.class, null, value);
    }

}
