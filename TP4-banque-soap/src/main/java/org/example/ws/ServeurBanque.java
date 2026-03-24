package org.example.ws;

import javax.xml.ws.Endpoint;

public class ServeurBanque {
    public static void main(String[] args) {
        String url = "http://localhost:9001/banque";
        System.out.println("Démarrage du Serveur Banque...");
        Endpoint.publish(url, new BanqueServiceImp());
        System.out.println("Web Service Banque publié sur : " + url);
        System.out.println("WSDL : " + url + "?wsdl");
    }
}