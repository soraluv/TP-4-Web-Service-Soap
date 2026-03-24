package org.example.ws;

import javax.jws.WebService;

@WebService(endpointInterface = "org.example.ws.ICalculatrice")
public class CalculatriceImp implements ICalculatrice {
    @Override
    public double add(double x, double y) {
        System.out.println("Addition de " + x + " et " + y);
        return x + y;
    }

    @Override
    public double multiply(double x, double y) {
        System.out.println("Multiplication de " + x + " et " + y);
        return x * y;
    }
}