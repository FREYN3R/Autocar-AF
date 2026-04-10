
/**
 * Clase base abstracta para todos los vehículos del sistema AutoCar.
 * Implementa Cloneable para soportar el patrón Prototype.
 *
 * Patrón: PROTOTYPE
 * Justificación: Permite clonar plantillas predefinidas de vehículos y
 * personalizar solo los atributos necesarios (como la placa), sin necesidad
 * de conocer los detalles internos de construcción de cada tipo.
 */
public abstract class Vehiculo implements Cloneable {

    protected String tipo;        // "Auto", "Van", "CamionLigero"
    protected String placa;
    protected String modelo;
    protected int autonomiaKm;    // Autonomía en kilómetros (para ordenamiento)
    protected String tipoCarga;   // "Eléctrico" o "Híbrido"
    protected int capacidadPasajeros;

    // Constructor para inicializar la plantilla base
    public Vehiculo(String tipo, String modelo, int autonomiaKm,
                    String tipoCarga, int capacidadPasajeros) {
        this.tipo = tipo;
        this.modelo = modelo;
        this.autonomiaKm = autonomiaKm;
        this.tipoCarga = tipoCarga;
        this.capacidadPasajeros = capacidadPasajeros;
        this.placa = "SIN_PLACA"; // Las plantillas no tienen placa asignada
    }

    /**
     * Crea una copia profunda del vehículo (núcleo del patrón Prototype).
     * Sobrescribe Object.clone() para hacerlo público.
     */
    @Override
    public Vehiculo clone() {
        try {
            return (Vehiculo) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Error al clonar vehículo: " + e.getMessage());
        }
    }

    // ── Getters y Setters ──────────────────────────────────────────────────

    public String getPlaca() { return placa; }

    public void setPlaca(String placa) {
        if (placa == null || placa.isBlank())
            throw new IllegalArgumentException("La placa no puede estar vacía.");
        this.placa = placa.toUpperCase();
    }

    public String getTipo()              { return tipo; }
    public String getModelo()            { return modelo; }
    public int    getAutonomiaKm()       { return autonomiaKm; }
    public String getTipoCarga()         { return tipoCarga; }
    public int    getCapacidadPasajeros(){ return capacidadPasajeros; }

    /**
     * Método abstracto: cada subclase muestra su descripción específica.
     */
    public abstract String describir();

    @Override
    public String toString() {
        return String.format("[%s] Placa: %-10s | Modelo: %-20s | Autonomía: %4d km | %s | %d pasajeros",
                tipo, placa, modelo, autonomiaKm, tipoCarga, capacidadPasajeros);
    }
}