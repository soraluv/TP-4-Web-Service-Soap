
package com.example.client.electroshop;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour predireVentes complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="predireVentes"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="magasin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "predireVentes", propOrder = {
    "magasin"
})
public class PredireVentes {

    protected String magasin;

    /**
     * Obtient la valeur de la propriété magasin.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMagasin() {
        return magasin;
    }

    /**
     * Définit la valeur de la propriété magasin.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMagasin(String value) {
        this.magasin = value;
    }

}
