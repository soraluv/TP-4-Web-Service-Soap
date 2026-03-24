package org.example;

import com.example.client.electroshop.ElectroShopServiceImplService;
import com.example.client.electroshop.IElectroShopService;
import java.util.Date;
import java.util.GregorianCalendar;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

public class MainElectroShop {
    public static void main(String[] args) {
        System.out.println("CLIENT ELECTROSHOP (9002)");
        try {
            ElectroShopServiceImplService service = new ElectroShopServiceImplService();
            IElectroShopService port = service.getElectroShopServiceImplPort();

            // Création d'une date compatible SOAP
            GregorianCalendar cal = new GregorianCalendar();
            cal.setTime(new Date());
            XMLGregorianCalendar xmlDate = DatatypeFactory.newInstance().newXMLGregorianCalendar(cal);

            // Test 1 : Ajouter une vente
            String mag = "Casablanca_Store";
            boolean ok = port.ajouterVente(mag, "TV LED", 1, 4000.0, xmlDate);
            if(ok) System.out.println("Vente enregistrée pour " + mag);

            // Test 2 : Prédiction (Régression linéaire)
            double prediction = port.predireVentes(mag);
            System.out.println("Prédiction du CA pour demain : " + String.format("%.2f", prediction) + " DH");

        } catch (Exception e) {
            System.err.println("Erreur ElectroShop : Vérifiez le port 9002");
            e.printStackTrace();
        }
    }
}