package org.example;

import com.example.client.banque.BanqueServiceImpService; 
import com.example.client.banque.IBanqueService;         
import com.example.client.banque.Compte;                 

public class MainBanque {
    public static void main(String[] args) {
        System.out.println("   CONNEXION AU GAB (CLIENT BANQUE) ");

        try {
            // 1. Connexion au service
            BanqueServiceImpService service = new BanqueServiceImpService();
            IBanqueService port = service.getBanqueServiceImpPort();

            // 2. Consulter le solde du compte 1
            int idTest = 1;
            System.out.println("Consultation solde compte " + idTest + " : " + port.getSolde(idTest) + " DH");

            // 3.Faire un versement
            double versement = 500.0;
            System.out.println("Versement de " + versement + " DH...");
            double nouveauSolde = port.verser(idTest, versement);
            System.out.println("Nouveau solde : " + nouveauSolde + " DH");

            // 4.Récupérer l'objet Compte complet
            Compte cp = port.getCompte(idTest);
            System.out.println("Détails du compte reçu du serveur :");
            System.out.println(" --> ID : " + cp.getId());
            System.out.println(" --> SOLDE : " + cp.getSolde());

        } catch (Exception e) {
            System.err.println("Erreur ");
            e.printStackTrace();
        }
    }
}