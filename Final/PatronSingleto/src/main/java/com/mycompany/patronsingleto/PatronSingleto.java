package com.mycompany.patronsingleto;

// --- CLASE ABSTRACTA ---
abstract class ServicioBase {
    protected String nombreServicio;
    
    public ServicioBase(String nombre) {
        this.nombreServicio = nombre;
    }
    
    // Método abstracto que las hijas deben implementar
    public abstract void inicializarServicio();
}

// --- CLASE CONCRETA CON SINGLETON ---
class GymConfiguracion extends ServicioBase {
    
    // 1. Instancia estática privada (volatile para seguridad en hilos)
    private static volatile GymConfiguracion instancia;
    
    private String baseDeDatosUrl;
    private int maximoSocios;

    // 2. Constructor PRIVADO para evitar "new GymConfiguracion()"
    private GymConfiguracion() {
        super("Servicio de Configuración Core");
        this.baseDeDatosUrl = "jdbc:postgresql://localhost:5432/gym_os";
        this.maximoSocios = 500;
    }

    // 3. Método global de acceso (Double-checked locking)
    public static GymConfiguracion getInstancia() {
        if (instancia == null) {
            synchronized (GymConfiguracion.class) {
                if (instancia == null) {
                    instancia = new GymConfiguracion();
                }
            }
        }
        return instancia;
    }

    // --- SOBREESCRITURA (Override) ---
    @Override
    public void inicializarServicio() {
        System.out.println("Inicializando " + nombreServicio + " conectando a: " + baseDeDatosUrl);
    }

    // --- SOBRECARGA (Overload) ---
    public void actualizarLimiteSocios(int nuevoLimite) {
        this.maximoSocios = nuevoLimite;
        System.out.println("Límite actualizado a: " + this.maximoSocios);
    }

    // --- SOBRECARGA (Overload): Mismo nombre, recibe más parámetros ---
    public void actualizarLimiteSocios(int nuevoLimite, String motivoAdmin) {
        this.maximoSocios = nuevoLimite;
        System.out.println("Límite actualizado a: " + this.maximoSocios + " | Motivo: " + motivoAdmin);
    }
}

// --- CLASE MAIN PARA INSTANCIAR ---
public class PatronSingleto {
    public static void main(String[] args) {
        // Obtenemos la instancia
        GymConfiguracion config1 = GymConfiguracion.getInstancia();
        config1.inicializarServicio();
        
        // Demostramos la sobrecarga
        config1.actualizarLimiteSocios(600);
        config1.actualizarLimiteSocios(800, "Ampliación de sucursal");

        // Verificamos que es la misma instancia
        GymConfiguracion config2 = GymConfiguracion.getInstancia();
        System.out.println("¿Son la misma instancia en memoria?: " + (config1 == config2));
    }
}