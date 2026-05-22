package com.mycompany.mainstrategy;

public class EnvioMensajeriaPrivada extends EstrategiaEnvio {
    public EnvioMensajeriaPrivada() {
        super("Andreani Express");
    }
    @Override
    public double calcularCosto(double pesoKg) {
        return 3500.0 + (pesoKg * 500.0);
    }
}