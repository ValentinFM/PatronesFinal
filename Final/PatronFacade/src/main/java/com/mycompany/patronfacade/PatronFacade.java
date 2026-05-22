package com.mycompany.patronfacade;

// --- CLASE ABSTRACTA (Subsistema) ---
abstract class ActivoFinanciero {
    protected String ticker;
    
    public ActivoFinanciero(String ticker) {
        this.ticker = ticker;
    }
    
    public abstract void registrarOperacion(int cantidad);
}

// --- SOBREESCRITURA (Subsistema concreto) ---
class Cedear extends ActivoFinanciero {
    public Cedear(String ticker) {
        super(ticker);
    }

    @Override
    public void registrarOperacion(int cantidad) {
        System.out.println("Registrando en el portafolio: " + cantidad + " CEDEARs de " + ticker);
    }
}

// --- SUBSISTEMAS COMPLEJOS ---
class CuentaBancaria {
    public boolean verificarFondo(double total) {
        System.out.println("Verificando fondos disponibles para operar...");
        return true; // Simulación q si hay fondos
    }
    public void descontarSaldo(double total) {
        System.out.println("Saldo descontado: $" + total);
    }
}

class MercadoValores {
    public double cotizar(String ticker) {
        return 12500.50; // Simulación de precio de mercado
    }
}

// --- LA FACHADA (FACADE) ---
class BrokerFacade {
    private CuentaBancaria cuenta;
    private MercadoValores mercado;

    public BrokerFacade() {
        this.cuenta = new CuentaBancaria();
        this.mercado = new MercadoValores();
    }

    // --- SOBRECARGA (Overload): Orden a precio de mercado ---
    public void comprarActivo(String ticker, int cantidad) {
        System.out.println("\n--- Iniciando compra Market: " + ticker + " ---");
        double precioActual = mercado.cotizar(ticker);
        ejecutarCompra(ticker, cantidad, precioActual);
    }

    // --- SOBRECARGA (Overload): Orden con precio límite ---
    public void comprarActivo(String ticker, int cantidad, double precioLimite) {
        System.out.println("\n--- Iniciando compra Limit: " + ticker + " a tope de $" + precioLimite + " ---");
        double precioActual = mercado.cotizar(ticker);
        
        if (precioActual <= precioLimite) {
            ejecutarCompra(ticker, cantidad, precioActual);
        } else {
            System.out.println("Operación rechazada: El precio de mercado ($" + precioActual + ") supera su límite.");
        }
    }
    
    // Método privado interno de la fachada
    private void ejecutarCompra(String ticker, int cantidad, double precioEjecucion) {
        double total = precioEjecucion * cantidad;
        if (cuenta.verificarFondo(total)) {
            cuenta.descontarSaldo(total);
            ActivoFinanciero activo = new Cedear(ticker);
            activo.registrarOperacion(cantidad);
            System.out.println("Operación exitosa.");
        }
    }
}

// --- CLASE MAIN PARA INSTANCIAR ---
public class PatronFacade {
    public static void main(String[] args) {
        BrokerFacade miBroker = new BrokerFacade();

        // El cliente no interactúa con CuentaBancaria ni MercadoValores directamente,
        // solo usa la fachada limpia y sencilla.
        
        // Prueba 1: Compra normal (Sobrecarga 1)
        miBroker.comprarActivo("AAPL", 10);
        
        // Prueba 2: Compra con precio límite estricto (Sobrecarga 2)
        miBroker.comprarActivo("ASML", 5, 12000.00); 
    }
}