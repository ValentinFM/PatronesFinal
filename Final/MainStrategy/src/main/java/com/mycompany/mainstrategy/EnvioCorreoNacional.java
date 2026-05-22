package com.mycompany.mainstrategy;

public class EnvioCorreoNacional extends EstrategiaEnvio {
    public EnvioCorreoNacional() {
        super("Correo Argentino");
    }
    @Override
    public double calcularCosto(double pesoKg) {
        return 1500.0 + (pesoKg * 200.0);
    }
}
