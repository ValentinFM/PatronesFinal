package com.mycompany.mainstrategy;

public class PedidoEcommerce {
    private EstrategiaEnvio estrategiaActual;
    private double pesoTotal;
    public PedidoEcommerce(double pesoTotal) {
        this.pesoTotal = pesoTotal;
    }
    public void setEstrategia(EstrategiaEnvio estrategia) {
        this.estrategiaActual = estrategia;
    }
    // --- SOBRECARGA 1 --
    public void procesarEnvio() {
        if (estrategiaActual == null) throw new IllegalStateException("Falta envío");
        estrategiaActual.imprimirEtiqueta();
        System.out.println("Costo total: $" + estrategiaActual.calcularCosto(pesoTotal));
    }
    // --- SOBRECARGA 2 --
    public void procesarEnvio(double valorDeclarado) {
        if (estrategiaActual == null) throw new IllegalStateException("Falta envío");
        estrategiaActual.imprimirEtiqueta();
        double costoEnvio = estrategiaActual.calcularCosto(pesoTotal);
        double costoSeguro = valorDeclarado * 0.05; 
        System.out.println("Total a pagar con seguro: $" + (costoEnvio + costoSeguro));
    }
}