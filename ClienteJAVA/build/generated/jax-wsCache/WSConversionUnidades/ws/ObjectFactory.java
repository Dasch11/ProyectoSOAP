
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

    private final static QName _CelsiusAFahrenheiit_QNAME = new QName("http://ws/", "Celsius_a_Fahrenheiit");
    private final static QName _CelsiusAFahrenheiitResponse_QNAME = new QName("http://ws/", "Celsius_a_FahrenheiitResponse");
    private final static QName _FahrenheitACelsius_QNAME = new QName("http://ws/", "Fahrenheit_a_Celsius");
    private final static QName _FahrenheitACelsiusResponse_QNAME = new QName("http://ws/", "Fahrenheit_a_CelsiusResponse");
    private final static QName _KmAMillas_QNAME = new QName("http://ws/", "Km_a_Millas");
    private final static QName _KmAMillasResponse_QNAME = new QName("http://ws/", "Km_a_MillasResponse");
    private final static QName _MillasAKm_QNAME = new QName("http://ws/", "Millas_a_Km");
    private final static QName _MillasAKmResponse_QNAME = new QName("http://ws/", "Millas_a_KmResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: ws
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CelsiusAFahrenheiit }
     * 
     */
    public CelsiusAFahrenheiit createCelsiusAFahrenheiit() {
        return new CelsiusAFahrenheiit();
    }

    /**
     * Create an instance of {@link CelsiusAFahrenheiitResponse }
     * 
     */
    public CelsiusAFahrenheiitResponse createCelsiusAFahrenheiitResponse() {
        return new CelsiusAFahrenheiitResponse();
    }

    /**
     * Create an instance of {@link FahrenheitACelsius }
     * 
     */
    public FahrenheitACelsius createFahrenheitACelsius() {
        return new FahrenheitACelsius();
    }

    /**
     * Create an instance of {@link FahrenheitACelsiusResponse }
     * 
     */
    public FahrenheitACelsiusResponse createFahrenheitACelsiusResponse() {
        return new FahrenheitACelsiusResponse();
    }

    /**
     * Create an instance of {@link KmAMillas }
     * 
     */
    public KmAMillas createKmAMillas() {
        return new KmAMillas();
    }

    /**
     * Create an instance of {@link KmAMillasResponse }
     * 
     */
    public KmAMillasResponse createKmAMillasResponse() {
        return new KmAMillasResponse();
    }

    /**
     * Create an instance of {@link MillasAKm }
     * 
     */
    public MillasAKm createMillasAKm() {
        return new MillasAKm();
    }

    /**
     * Create an instance of {@link MillasAKmResponse }
     * 
     */
    public MillasAKmResponse createMillasAKmResponse() {
        return new MillasAKmResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CelsiusAFahrenheiit }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "Celsius_a_Fahrenheiit")
    public JAXBElement<CelsiusAFahrenheiit> createCelsiusAFahrenheiit(CelsiusAFahrenheiit value) {
        return new JAXBElement<CelsiusAFahrenheiit>(_CelsiusAFahrenheiit_QNAME, CelsiusAFahrenheiit.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CelsiusAFahrenheiitResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "Celsius_a_FahrenheiitResponse")
    public JAXBElement<CelsiusAFahrenheiitResponse> createCelsiusAFahrenheiitResponse(CelsiusAFahrenheiitResponse value) {
        return new JAXBElement<CelsiusAFahrenheiitResponse>(_CelsiusAFahrenheiitResponse_QNAME, CelsiusAFahrenheiitResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FahrenheitACelsius }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "Fahrenheit_a_Celsius")
    public JAXBElement<FahrenheitACelsius> createFahrenheitACelsius(FahrenheitACelsius value) {
        return new JAXBElement<FahrenheitACelsius>(_FahrenheitACelsius_QNAME, FahrenheitACelsius.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FahrenheitACelsiusResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "Fahrenheit_a_CelsiusResponse")
    public JAXBElement<FahrenheitACelsiusResponse> createFahrenheitACelsiusResponse(FahrenheitACelsiusResponse value) {
        return new JAXBElement<FahrenheitACelsiusResponse>(_FahrenheitACelsiusResponse_QNAME, FahrenheitACelsiusResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link KmAMillas }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "Km_a_Millas")
    public JAXBElement<KmAMillas> createKmAMillas(KmAMillas value) {
        return new JAXBElement<KmAMillas>(_KmAMillas_QNAME, KmAMillas.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link KmAMillasResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "Km_a_MillasResponse")
    public JAXBElement<KmAMillasResponse> createKmAMillasResponse(KmAMillasResponse value) {
        return new JAXBElement<KmAMillasResponse>(_KmAMillasResponse_QNAME, KmAMillasResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link MillasAKm }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "Millas_a_Km")
    public JAXBElement<MillasAKm> createMillasAKm(MillasAKm value) {
        return new JAXBElement<MillasAKm>(_MillasAKm_QNAME, MillasAKm.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link MillasAKmResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws/", name = "Millas_a_KmResponse")
    public JAXBElement<MillasAKmResponse> createMillasAKmResponse(MillasAKmResponse value) {
        return new JAXBElement<MillasAKmResponse>(_MillasAKmResponse_QNAME, MillasAKmResponse.class, null, value);
    }

}
