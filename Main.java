// Archivo: Main.java
// 1. Interfaz del Producto
interface ServicioEnvio {
    double calcularCosto(double pesoKg, double distanciaKm);
    int obtenerTiempoEntregaDias();
    void mostrarDetalles(double pesoKg, double distanciaKm);
}

// 2. Productos Concretos
class CorreoPostalTradicional implements ServicioEnvio {
    @Override
    public double calcularCosto(double pesoKg, double distanciaKm) {
        // Tarifa base $500 + $50 por kg + $10 por km
        return 500.0 + (pesoKg * 50.0) + (distanciaKm * 10.0);
    }

    @Override
    public int obtenerTiempoEntregaDias() {
        return 7;
    }

    @Override
    public void mostrarDetalles(double pesoKg, double distanciaKm) {
        System.out.println("[CORREO POSTAL TRADICIONAL]");
        System.out.println("Costo calculado: $" + calcularCosto(pesoKg, distanciaKm));
        System.out.println("Plazo estimado de entrega: " + obtenerTiempoEntregaDias() + " días hábiles.");
    }
}

class EnvioExpresoPrivado implements ServicioEnvio {
    @Override
    public double calcularCosto(double pesoKg, double distanciaKm) {
        // Tarifa base $2000 (recargo expreso) + $80 por kg + $20 por km
        return 2000.0 + (pesoKg * 80.0) + (distanciaKm * 20.0);
    }

    @Override
    public int obtenerTiempoEntregaDias() {
        return 2;
    }

    @Override
    public void mostrarDetalles(double pesoKg, double distanciaKm) {
        System.out.println("[ENVÍO EXPRESO PRIVADO]");
        System.out.println("Costo calculado: $" + calcularCosto(pesoKg, distanciaKm));
        System.out.println("Plazo estimado de entrega: " + obtenerTiempoEntregaDias() + " días (Prioritario).");
    }
}

class RetiroSucursal implements ServicioEnvio {
    @Override
    public double calcularCosto(double pesoKg, double distanciaKm) {
        // Costo fijo simbólico por manejo de paquete
        return 200.0;
    }

    @Override
    public int obtenerTiempoEntregaDias() {
        return 1;
    }

    @Override
    public void mostrarDetalles(double pesoKg, double distanciaKm) {
        System.out.println("[RETIRO EN SUCURSAL]");
        System.out.println("Costo de gestión: $" + calcularCosto(pesoKg, distanciaKm));
        System.out.println("Disponible para retirar en: " + obtenerTiempoEntregaDias() + " día hábil.");
    }
}

// 3. Creador Abstracto (Factory Method)
abstract class CreadorEnvio {
    // Métodos Abstractos
    public abstract ServicioEnvio crearServicioEnvio();
    public abstract boolean validarDestino(String codigoPostal, double distanciaKm);

    // Lógica de negocio centralizada
    public void procesarEnvio(double pesoKg, double distanciaKm, String codigoPostal) {
        System.out.println("[SISTEMA LOGÍSTICO] Evaluando solicitud de envío a CP: " + codigoPostal + " (" + distanciaKm + " km)...");
        if (!validarDestino(codigoPostal, distanciaKm)) {
            System.out.println("[ERROR LOGÍSTICO] El destino no cumple con los requisitos del transportista seleccionado.\n");
            return;
        }
        System.out.println("[SISTEMA LOGÍSTICO] Destino validado correctamente.");
        ServicioEnvio servicio = crearServicioEnvio();
        servicio.mostrarDetalles(pesoKg, distanciaKm);
        System.out.println("[SISTEMA LOGÍSTICO] Cálculo logístico completado con éxito.\n");
    }
}

// 4. Creadores Concretos
class CreadorCorreoPostal extends CreadorEnvio {
    @Override
    public ServicioEnvio crearServicioEnvio() {
        return new CorreoPostalTradicional();
    }

    @Override
    public boolean validarDestino(String codigoPostal, double distanciaKm) {
        // El correo nacional cubre distancias estándar
        return codigoPostal != null && !codigoPostal.isEmpty() && distanciaKm > 0 && distanciaKm <= 1500;
    }
}

class CreadorEnvioExpreso extends CreadorEnvio {
    @Override
    public ServicioEnvio crearServicioEnvio() {
        return new EnvioExpresoPrivado();
    }

    @Override
    public boolean validarDestino(String codigoPostal, double distanciaKm) {
        // El servicio expreso solo cubre hasta 500 km de radio
        return codigoPostal != null && !codigoPostal.isEmpty() && distanciaKm > 0 && distanciaKm <= 500;
    }
}

class CreadorRetiroSucursal extends CreadorEnvio {
    @Override
    public ServicioEnvio crearServicioEnvio() {
        return new RetiroSucursal();
    }

    @Override
    public boolean validarDestino(String codigoPostal, double distanciaKm) {
        // Solo permite retiro si la distancia a la sucursal es menor o igual a 30 km
        return distanciaKm <= 30.0;
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println(" FACTORÍA DE MÉTODOS DE ENVÍO LOGÍSTICO (E-COMMERCE) ");
        System.out.println("==================================================\n");

        CreadorEnvio creadorPostal = new CreadorCorreoPostal();
        CreadorEnvio creadorExpreso = new CreadorEnvioExpreso();
        CreadorEnvio creadorSucursal = new CreadorRetiroSucursal();

        System.out.println("--- Caso 1: Envío Postal Tradicional (Distancia: 450 km) ---");
        creadorPostal.procesarEnvio(3.5, 450.0, "C1425");

        System.out.println("--- Caso 2: Envío Expreso Privado (Distancia: 120 km) ---");
        creadorExpreso.procesarEnvio(2.0, 120.0, "B7600");

        System.out.println("--- Caso 3: Retiro en Sucursal Cercana (Distancia: 8 km) ---");
        creadorSucursal.procesarEnvio(5.0, 8.0, "C1001");

        System.out.println("--- Caso 4: Intento Expreso fuera de cobertura (Distancia: 800 km) ---");
        creadorExpreso.procesarEnvio(1.5, 800.0, "X5000");
    }
}
