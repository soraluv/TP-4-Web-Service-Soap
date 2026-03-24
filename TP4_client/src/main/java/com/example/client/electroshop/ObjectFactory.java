
package com.example.client.electroshop;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.example.client.electroshop package. 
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

    private final static QName _AjouterVente_QNAME = new QName("http://ws.example.org/", "ajouterVente");
    private final static QName _AjouterVenteResponse_QNAME = new QName("http://ws.example.org/", "ajouterVenteResponse");
    private final static QName _ConsulterCA_QNAME = new QName("http://ws.example.org/", "consulterCA");
    private final static QName _ConsulterCAResponse_QNAME = new QName("http://ws.example.org/", "consulterCAResponse");
    private final static QName _PredireVentes_QNAME = new QName("http://ws.example.org/", "predireVentes");
    private final static QName _PredireVentesResponse_QNAME = new QName("http://ws.example.org/", "predireVentesResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.example.client.electroshop
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link AjouterVente }
     * 
     */
    public AjouterVente createAjouterVente() {
        return new AjouterVente();
    }

    /**
     * Create an instance of {@link AjouterVenteResponse }
     * 
     */
    public AjouterVenteResponse createAjouterVenteResponse() {
        return new AjouterVenteResponse();
    }

    /**
     * Create an instance of {@link ConsulterCA }
     * 
     */
    public ConsulterCA createConsulterCA() {
        return new ConsulterCA();
    }

    /**
     * Create an instance of {@link ConsulterCAResponse }
     * 
     */
    public ConsulterCAResponse createConsulterCAResponse() {
        return new ConsulterCAResponse();
    }

    /**
     * Create an instance of {@link PredireVentes }
     * 
     */
    public PredireVentes createPredireVentes() {
        return new PredireVentes();
    }

    /**
     * Create an instance of {@link PredireVentesResponse }
     * 
     */
    public PredireVentesResponse createPredireVentesResponse() {
        return new PredireVentesResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AjouterVente }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AjouterVente }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "ajouterVente")
    public JAXBElement<AjouterVente> createAjouterVente(AjouterVente value) {
        return new JAXBElement<AjouterVente>(_AjouterVente_QNAME, AjouterVente.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AjouterVenteResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AjouterVenteResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "ajouterVenteResponse")
    public JAXBElement<AjouterVenteResponse> createAjouterVenteResponse(AjouterVenteResponse value) {
        return new JAXBElement<AjouterVenteResponse>(_AjouterVenteResponse_QNAME, AjouterVenteResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsulterCA }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsulterCA }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "consulterCA")
    public JAXBElement<ConsulterCA> createConsulterCA(ConsulterCA value) {
        return new JAXBElement<ConsulterCA>(_ConsulterCA_QNAME, ConsulterCA.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsulterCAResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsulterCAResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "consulterCAResponse")
    public JAXBElement<ConsulterCAResponse> createConsulterCAResponse(ConsulterCAResponse value) {
        return new JAXBElement<ConsulterCAResponse>(_ConsulterCAResponse_QNAME, ConsulterCAResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PredireVentes }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PredireVentes }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "predireVentes")
    public JAXBElement<PredireVentes> createPredireVentes(PredireVentes value) {
        return new JAXBElement<PredireVentes>(_PredireVentes_QNAME, PredireVentes.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PredireVentesResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PredireVentesResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "predireVentesResponse")
    public JAXBElement<PredireVentesResponse> createPredireVentesResponse(PredireVentesResponse value) {
        return new JAXBElement<PredireVentesResponse>(_PredireVentesResponse_QNAME, PredireVentesResponse.class, null, value);
    }

}
