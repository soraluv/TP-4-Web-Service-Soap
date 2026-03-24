package org.example.ws;

import org.example.model.Compte;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
@WebService
public interface IBanqueService {
    
    @WebMethod
    double getSolde(@WebParam(name = "id") int id);

    @WebMethod
    double verser(@WebParam(name = "id") int id, @WebParam(name = "montant") double mt);

    @WebMethod
    double retirer(@WebParam(name = "id") int id, @WebParam(name = "montant") double mt);

    @WebMethod
    Compte getCompte(@WebParam(name = "id") int id);
}