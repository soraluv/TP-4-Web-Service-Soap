package org.example;

import com.example.client.calculatrice.CalculatriceImpService;
import com.example.client.calculatrice.ICalculatrice;

public class Main {
    public static void main(String[] args) {
        System.out.println("  TEST DU CLIENT SOAP ");

        try {
            CalculatriceImpService service = new CalculatriceImpService();
            ICalculatrice port = service.getCalculatriceImpPort();

            double a = 50;
            double b = 40;

            System.out.println("Envoi au serveur : " + a + " + " + b);
            double resultat = port.add(a, b);
            System.out.println("Réponse du serveur (Addition) : " + resultat);

            System.out.println("Réponse du serveur (Multiplication) : " + port.multiply(a, b));

        } catch (Exception e) {
            System.err.println("Erreur!!");
            e.printStackTrace();
        }
    }
}