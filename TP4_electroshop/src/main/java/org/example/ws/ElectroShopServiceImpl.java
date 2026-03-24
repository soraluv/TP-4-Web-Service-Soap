package org.example.ws;

import org.example.model.Vente; // lll
import javax.jws.WebService;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
@WebService(endpointInterface = "org.example.ws.IElectroShopService")
public class ElectroShopServiceImpl implements IElectroShopService {
    private List<Vente> baseVentes = new ArrayList<>();

    @Override
    public boolean ajouterVente(String magasin, String produit, int quantite, double prixUnitaire, Date dateVente) {
        return baseVentes.add(new Vente(magasin, produit, quantite, prixUnitaire, dateVente));
    }

    @Override
    public double consulterCA(String magasin, Date dateDebut, Date dateFin) {
        return baseVentes.stream()
            .filter(v -> v.getMagasin().equals(magasin))
            .filter(v -> v.getDateVente().after(dateDebut) && v.getDateVente().before(dateFin))
            .mapToDouble(Vente::getMontantTotal)
            .sum();
    }

    @Override
    public double predireVentes(String magasin) {
        
        double[] y = {1200.0, 1500.0, 1300.0, 1700.0, 1600.0}; 
        int n = y.length;

        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0;
        for (int i = 0; i < n; i++) {
            sumX += i;
            sumY += y[i];
            sumXY += i * y[i];
            sumX2 += i * i;
        }

        double a = (n * sumXY - sumX * sumY) / (n * sumX2 - sumX * sumX);
        double b = (sumY - a * sumX) / n;

        // Prédiction pour le jour suivant (x = 5)
        return a * 5 + b;
    }
}