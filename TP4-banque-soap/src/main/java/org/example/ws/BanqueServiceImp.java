package org.example.ws;

import org.example.model.Compte;
import javax.jws.WebService;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@WebService(endpointInterface = "org.example.ws.IBanqueService")
public class BanqueServiceImp implements IBanqueService {
    
    // Simulation d'une base de données
    private Map<Integer, Compte> comptes = new HashMap<>();

    public BanqueServiceImp() {
        // Ajout de deux comptes pour tester
        comptes.put(1, new Compte(1, 8000.0, new Date()));
        comptes.put(2, new Compte(2, 450.0, new Date()));
    }

    @Override
    public double getSolde(int id) {
        return comptes.get(id).getSolde();
    }

    @Override
    public double verser(int id, double mt) {
        Compte cp = comptes.get(id);
        cp.setSolde(cp.getSolde() + mt);
        return cp.getSolde();
    }

    @Override
    public double retirer(int id, double mt) {
        Compte cp = comptes.get(id);
        if (mt > cp.getSolde()) throw new RuntimeException("Solde insuffisant");
        cp.setSolde(cp.getSolde() - mt);
        return cp.getSolde();
    }

    @Override
    public Compte getCompte(int id) {
        return comptes.get(id);
    }
}