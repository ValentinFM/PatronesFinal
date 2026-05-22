package com.mycompany.cajas;

public class Cajas {
    public static void main(String[] args) {
        
        // Creamos una implementación rápida y real solo para que el Main funcione
        LectorDeTarjetas lectorReal = new LectorDeTarjetas() {
            @Override
            public boolean esClienteVip(String dni) {
                return dni.equals("123456"); // Solo este DNI es VIP
            }
        };

        CajaRegistradora miCaja = new CajaRegistradora(lectorReal);

        System.out.println("Cobrando a cliente Normal (DNI 111): $" + miCaja.cobrar("111", 1000.0));
        System.out.println("Cobrando a cliente VIP (DNI 123456): $" + miCaja.cobrar("123456", 1000.0));
    }
}