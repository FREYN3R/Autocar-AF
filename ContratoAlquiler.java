

/**
 * ════════════════════════════════════════════════════════════════════════════
 * PATRÓN: BUILDER
 * ════════════════════════════════════════════════════════════════════════════
 * ContratoAlquiler es el PRODUCTO: el objeto complejo que se construye.
 * Solo puede instanciarse a través de ContratoBuilder (constructor privado),
 * garantizando que siempre esté en un estado válido y consistente.
 *
 * VENTAJAS frente al Abstract Factory en este contexto:
 *  - El Builder permite aplicar reglas de negocio DURANTE la construcción
 *    (ej: descuento automático por plazo largo).
 *  - Separa "cómo se construye" de "qué se construye", facilitando testing.
 *  - El fluido API (method chaining) hace el código cliente muy legible.
 *
 * LIMITACIÓN reconocida:
 *  - Si se necesitara garantizar familias de objetos coherentes entre sí
 *    (ej: plan + accesorio siempre compatibles por tipo de cliente),
 *    el Abstract Factory sería más adecuado.
 * ════════════════════════════════════════════════════════════════════════════
 */
public class ContratoAlquiler {

    // ── Campos del contrato ──────────────────────────────────────────────────

    // Obligatorios
    private final String     numeroContrato;
    private final String     nombreCliente;
    private final String     tipoCliente;       // "Particular" | "Empresarial"
    private final Vehiculo   vehiculo;
    private final String     planAlquiler;      // "Diario" | "Semanal" | "Mensual"
    private final int        duracionDias;

    // Calculados
    private final double     tarifaDiaria;
    private final double     costoTotal;
    private final boolean    descuentoAplicado;

    // Opcionales
    private final boolean    incluyeGPS;
    private final boolean    incluyeSeguro;
    private final boolean    incluyeCargadorPortatil;
    private final String     observaciones;

    // Constructor privado: solo accesible desde el Builder
    private ContratoAlquiler(Builder b) {
        this.numeroContrato          = b.numeroContrato;
        this.nombreCliente           = b.nombreCliente;
        this.tipoCliente             = b.tipoCliente;
        this.vehiculo                = b.vehiculo;
        this.planAlquiler            = b.planAlquiler;
        this.duracionDias            = b.duracionDias;
        this.tarifaDiaria            = b.tarifaDiaria;
        this.descuentoAplicado       = b.descuentoAplicado;
        this.costoTotal              = b.costoTotal;
        this.incluyeGPS              = b.incluyeGPS;
        this.incluyeSeguro           = b.incluyeSeguro;
        this.incluyeCargadorPortatil = b.incluyeCargadorPortatil;
        this.observaciones           = b.observaciones;
    }

    // ── Getters (inmutabilidad: no hay setters) ──────────────────────────────

    public String  getNumeroContrato()          { return numeroContrato; }
    public String  getNombreCliente()           { return nombreCliente; }
    public String  getTipoCliente()             { return tipoCliente; }
    public Vehiculo getVehiculo()               { return vehiculo; }
    public String  getPlanAlquiler()            { return planAlquiler; }
    public int     getDuracionDias()            { return duracionDias; }
    public double  getTarifaDiaria()            { return tarifaDiaria; }
    public double  getCostoTotal()              { return costoTotal; }
    public boolean isDescuentoAplicado()        { return descuentoAplicado; }
    public boolean isIncluyeGPS()               { return incluyeGPS; }
    public boolean isIncluyeSeguro()            { return incluyeSeguro; }
    public boolean isIncluyeCargadorPortatil()  { return incluyeCargadorPortatil; }
    public String  getObservaciones()           { return observaciones; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔══════════════════════════════════════════════════════╗\n");
        sb.append("║          CONTRATO DE ALQUILER – AutoCar              ║\n");
        sb.append("╠══════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║  N° Contrato : %-36s║%n", numeroContrato));
        sb.append(String.format("║  Cliente     : %-36s║%n", nombreCliente + " (" + tipoCliente + ")"));
        sb.append(String.format("║  Vehículo    : %-36s║%n", vehiculo.getPlaca() + " – " + vehiculo.getModelo()));
        sb.append(String.format("║  Plan        : %-36s║%n", planAlquiler));
        sb.append(String.format("║  Duración    : %-36s║%n", duracionDias + " días"));
        sb.append(String.format("║  Tarifa/día  : $%-35.2f║%n", tarifaDiaria));
        sb.append(String.format("║  Descuento   : %-36s║%n", descuentoAplicado ? "SÍ (>30 días)" : "No"));
        sb.append(String.format("║  COSTO TOTAL : $%-35.2f║%n", costoTotal));
        sb.append("╠══════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║  GPS         : %-36s║%n", incluyeGPS              ? "✔" : "✘"));
        sb.append(String.format("║  Seguro      : %-36s║%n", incluyeSeguro            ? "✔" : "✘"));
        sb.append(String.format("║  Cargador    : %-36s║%n", incluyeCargadorPortatil  ? "✔" : "✘"));
        if (observaciones != null && !observaciones.isBlank())
            sb.append(String.format("║  Obs.        : %-36s║%n", observaciones));
        sb.append("╚══════════════════════════════════════════════════════╝\n");
        return sb.toString();
    }

    // ════════════════════════════════════════════════════════════════════════
    //  BUILDER (clase estática anidada)
    // ════════════════════════════════════════════════════════════════════════

    public static class Builder {

        // Campos obligatorios
        private String   numeroContrato;
        private String   nombreCliente;
        private String   tipoCliente;
        private Vehiculo vehiculo;
        private String   planAlquiler;
        private int      duracionDias;
        private double   tarifaDiaria;

        // Calculados internamente
        private boolean  descuentoAplicado = false;
        private double   costoTotal        = 0;

        // Opcionales (valores por defecto: false / null)
        private boolean  incluyeGPS              = false;
        private boolean  incluyeSeguro           = false;
        private boolean  incluyeCargadorPortatil = false;
        private String   observaciones           = "";

        /**
         * Inicia la construcción con los datos obligatorios del contrato.
         */
        public Builder(String numeroContrato, String nombreCliente,
                       String tipoCliente, Vehiculo vehiculo) {
            // Validaciones de campos obligatorios
            if (numeroContrato == null || numeroContrato.isBlank())
                throw new IllegalArgumentException("El número de contrato es obligatorio.");
            if (nombreCliente == null || nombreCliente.isBlank())
                throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
            if (!tipoCliente.equals("Particular") && !tipoCliente.equals("Empresarial"))
                throw new IllegalArgumentException("Tipo de cliente inválido. Use 'Particular' o 'Empresarial'.");
            if (vehiculo == null)
                throw new IllegalArgumentException("El vehículo es obligatorio.");

            this.numeroContrato = numeroContrato;
            this.nombreCliente  = nombreCliente;
            this.tipoCliente    = tipoCliente;
            this.vehiculo       = vehiculo;
        }

        /**
         * Define el plan y duración, y aplica reglas de negocio:
         * - Si duración > 30 días → descuento del 10%.
         * - Los clientes Empresariales tienen tarifa reducida base.
         */
        public Builder conPlan(String plan, int duracionDias, double tarifaDiariaBase) {
            if (duracionDias <= 0)
                throw new IllegalArgumentException("La duración debe ser mayor a 0 días.");
            if (tarifaDiariaBase <= 0)
                throw new IllegalArgumentException("La tarifa diaria debe ser positiva.");

            this.planAlquiler = plan;
            this.duracionDias = duracionDias;

            // Ajuste de tarifa por tipo de cliente
            double tarifa = tipoCliente.equals("Empresarial")
                    ? tarifaDiariaBase * 0.90   // 10% de descuento corporativo
                    : tarifaDiariaBase;

            // Regla de negocio: descuento adicional por plazo largo (>30 días)
            if (duracionDias > 30) {
                tarifa *= 0.90;
                this.descuentoAplicado = true;
            }

            this.tarifaDiaria = tarifa;
            this.costoTotal   = tarifa * duracionDias;
            return this;
        }

        // ── Accesorios opcionales (method chaining) ──────────────────────

        public Builder conGPS() {
            this.incluyeGPS = true;
            this.costoTotal += 5.0 * duracionDias; // $5/día extra
            return this;
        }

        public Builder conSeguro() {
            this.incluyeSeguro = true;
            this.costoTotal += 8.0 * duracionDias; // $8/día extra
            return this;
        }

        public Builder conCargadorPortatil() {
            this.incluyeCargadorPortatil = true;
            this.costoTotal += 3.0 * duracionDias; // $3/día extra
            return this;
        }

        public Builder conObservaciones(String texto) {
            this.observaciones = texto;
            return this;
        }

        /**
         * Valida el estado final y construye el ContratoAlquiler.
         * Garantiza que el plan haya sido configurado antes de construir.
         */
        public ContratoAlquiler build() {
            if (planAlquiler == null || planAlquiler.isBlank())
                throw new IllegalStateException("Debe configurar el plan antes de construir el contrato.");
            return new ContratoAlquiler(this);
        }
    }
}
