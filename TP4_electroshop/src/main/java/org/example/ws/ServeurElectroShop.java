package org.example.ws;

import javax.xml.ws.Endpoint;

public class ServeurElectroShop {
    public static void main(String[] args) {
        String url = "http://localhost:9002/electroshop";
        Endpoint.publish(url, new ElectroShopServiceImpl());
        System.out.println("Serveur ElectroShop démarré sur " + url);
        System.out.println("WSDL : " + url + "?wsdl");
    }
}