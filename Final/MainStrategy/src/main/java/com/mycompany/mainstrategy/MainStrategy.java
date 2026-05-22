package com.mycompany.mainstrategy;

public class MainStrategy {
    public static void main(String[] args) {
        PedidoEcommerce pedido = new PedidoEcommerce(5.0);
        System.out.println("--- Envío Económico ---");
        pedido.setEstrategia(new EnvioCorreoNacional());
        pedido.procesarEnvio();
        System.out.println("\n--- Envío Premium Asegurado ---");
        pedido.setEstrategia(new EnvioMensajeriaPrivada());
        pedido.procesarEnvio(15000.0); 
    }
}