package com.mycompany.cajas;

public class CajaRegistradora {
    private LectorDeTarjetas lector;

    // Pasamos el lector por acá para poder "trucarlo" después en el test
    public CajaRegistradora(LectorDeTarjetas lector) {
        this.lector = lector;
    }

    public double cobrar(String dni, double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }

        // Si el lector dice que es VIP, le cobramos el 80% (20% de descuento)
        if (lector.esClienteVip(dni)) {
            return monto * 0.80; 
        }

        // Si no, paga tarifa completa
        return monto;
    }
}