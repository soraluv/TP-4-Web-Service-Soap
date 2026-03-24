package org.example.ws;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.Date;

@WebService
public interface IElectroShopService {
    @WebMethod
    boolean ajouterVente(@WebParam(name="magasin") String magasin, @WebParam(name="produit") String produit, 
                         @WebParam(name="quantite") int quantite, @WebParam(name="prix") double prixUnitaire, 
                         @WebParam(name="date") Date dateVente);

    @WebMethod
    double consulterCA(@WebParam(name="magasin") String magasin, @WebParam(name="debut") Date dateDebut, @WebParam(name="fin") Date dateFin);

    @WebMethod
    double predireVentes(@WebParam(name="magasin") String magasin);
}