package com.mycompany.mainstrategy;

public abstract class EstrategiaEnvio {
    protected String empresaLogistica;
    public EstrategiaEnvio(String empresa) {
        this.empresaLogistica = empresa;
    }
    public abstract double calcularCosto(double pesoKg);
    
    public void imprimirEtiqueta() {
        System.out.println("Generando etiqueta para: " + empresaLogistica);
    }
}
