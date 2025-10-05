
package ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Km_a_Millas complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="Km_a_Millas"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="kilometros" type="{http://www.w3.org/2001/XMLSchema}double"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Km_a_Millas", propOrder = {
    "kilometros"
})
public class KmAMillas {

    protected double kilometros;

    /**
     * Obtiene el valor de la propiedad kilometros.
     * 
     */
    public double getKilometros() {
        return kilometros;
    }

    /**
     * Define el valor de la propiedad kilometros.
     * 
     */
    public void setKilometros(double value) {
        this.kilometros = value;
    }

}
