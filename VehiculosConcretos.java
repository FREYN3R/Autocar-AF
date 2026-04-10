

// ════════════════════════════════════════════════════════════════════════════
//  SUBCLASES CONCRETAS DE VEHÍCULO
//  Cada una representa un tipo de vehículo con características propias.
//  Son los "prototipos" que se registran en el RegistroPrototipos.
// ════════════════════════════════════════════════════════════════════════════

/**
 * Auto urbano eléctrico o híbrido.
 */
class Auto extends Vehiculo {

    public Auto(String modelo, int autonomiaKm, String tipoCarga) {
        super("Auto", modelo, autonomiaKm, tipoCarga, 5);
    }

    @Override
    public String describir() {
        return String.format("Auto %s (%s) – ideal para ciudad, autonomía %d km.",
                modelo, tipoCarga, autonomiaKm);
    }
}

// ────────────────────────────────────────────────────────────────────────────

/**
 * Van de pasajeros o carga ligera.
 */
class Van extends Vehiculo {

    public Van(String modelo, int autonomiaKm, String tipoCarga) {
        super("Van", modelo, autonomiaKm, tipoCarga, 9);
    }

    @Override
    public String describir() {
        return String.format("Van %s (%s) – capacidad para 9 personas, autonomía %d km.",
                modelo, tipoCarga, autonomiaKm);
    }
}

// ────────────────────────────────────────────────────────────────────────────

/**
 * Camión ligero para transporte de mercancía.
 */
class CamionLigero extends Vehiculo {

    private double cargaMaxToneladas;

    public CamionLigero(String modelo, int autonomiaKm, String tipoCarga,
                        double cargaMaxToneladas) {
        super("CamionLigero", modelo, autonomiaKm, tipoCarga, 2);
        this.cargaMaxToneladas = cargaMaxToneladas;
    }

    public double getCargaMaxToneladas() { return cargaMaxToneladas; }

    @Override
    public CamionLigero clone() {
        return (CamionLigero) super.clone(); // hereda clone() de Vehiculo
    }

    @Override
    public String describir() {
        return String.format("Camión Ligero %s (%s) – carga máx. %.1f t, autonomía %d km.",
                modelo, tipoCarga, cargaMaxToneladas, autonomiaKm);
    }
}
