
import java.util.Arrays;

/**
 * ════════════════════════════════════════════════════════════════════════════
 * PATRÓN: PROTOTYPE
 * ════════════════════════════════════════════════════════════════════════════
 * RegistroPrototipos actúa como una "fábrica de clones".
 * Almacena plantillas base de vehículos; cuando se necesita uno nuevo,
 * lo clona y le asigna la placa específica.
 *
 * VENTAJAS frente al Factory Method en este contexto:
 *  - Evitar constructores complejos repetitivos para cada variante.
 *  - Permite agregar nuevas plantillas en tiempo de ejecución sin cambiar código.
 *  - El costo de "new" se reemplaza por clone(), más eficiente si la
 *    inicialización es costosa.
 *
 * LIMITACIÓN reconocida:
 *  - Si Vehiculo tuviera referencias a objetos mutables complejos, se
 *    requeriría implementar copia profunda (deep copy) manualmente.
 * ════════════════════════════════════════════════════════════════════════════
 */
public class RegistroPrototipos {

    // Tabla de prototipos: clave = nombre de plantilla, valor = objeto base
    private static final java.util.HashMap<String, Vehiculo> prototipos = new java.util.HashMap<>();

    // Registro estático con las plantillas predefinidas de AutoCar
    static {
        prototipos.put("auto-electrico-urbano",
                new Auto("Renault Zoe Urbano", 395, "Eléctrico"));

        prototipos.put("auto-hibrido-ejecutivo",
                new Auto("Toyota Corolla Hybrid", 1050, "Híbrido"));

        prototipos.put("van-electrica-transporte",
                new Van("Maxus EV80", 300, "Eléctrico"));

        prototipos.put("van-hibrida-empresarial",
                new Van("Ford Transit Hybrid", 750, "Híbrido"));

        prototipos.put("camion-electrico-carga",
                new CamionLigero("BYD T3", 200, "Eléctrico", 1.5));
    }

    /**
     * Clona el prototipo indicado y asigna la placa al nuevo vehículo.
     *
     * @param clavePrototipo Clave registrada (ej: "auto-electrico-urbano")
     * @param placa          Placa única del vehículo a crear
     * @return Nueva instancia de Vehiculo lista para el inventario
     */
    public static Vehiculo crearDesdePrototipo(String clavePrototipo, String placa) {
        Vehiculo prototipo = prototipos.get(clavePrototipo);
        if (prototipo == null)
            throw new IllegalArgumentException("Prototipo no encontrado: " + clavePrototipo);

        Vehiculo clon = prototipo.clone(); // ← núcleo del patrón
        clon.setPlaca(placa);
        return clon;
    }

    /** Registra un nuevo prototipo (extensión sin modificar código existente). */
    public static void registrarPrototipo(String clave, Vehiculo prototipo) {
        prototipos.put(clave, prototipo);
    }

    /** Muestra las plantillas disponibles. */
    public static void listarPrototipos() {
        System.out.println("── Prototipos disponibles ──────────────────────────");
        prototipos.forEach((k, v) ->
                System.out.printf("  %-35s → %s%n", k, v.describir()));
    }
}


// ════════════════════════════════════════════════════════════════════════════
//  INVENTARIO DE VEHÍCULOS (array de objetos)
// ════════════════════════════════════════════════════════════════════════════

/**
 * Gestiona la flota de AutoCar usando un ARRAY de objetos Vehiculo.
 *
 * Operaciones implementadas:
 *   - agregar(Vehiculo)
 *   - buscarPorPlaca(String) → Vehiculo
 *   - ordenarPorAutonomia()  → insertion sort ascendente
 *   - listar()
 */
class Inventario {

    private static final int CAPACIDAD_MAX = 100;
    private Vehiculo[] flota;   // Array de objetos (requisito explícito del taller)
    private int cantidad;       // Número actual de vehículos

    public Inventario() {
        flota    = new Vehiculo[CAPACIDAD_MAX];
        cantidad = 0;
    }

    // ── Agregar ──────────────────────────────────────────────────────────────

    /**
     * Agrega un vehículo al inventario.
     * Valida que la placa no esté duplicada y que haya espacio.
     */
    public void agregar(Vehiculo v) {
        if (cantidad >= CAPACIDAD_MAX)
            throw new IllegalStateException("Inventario lleno (máx. " + CAPACIDAD_MAX + ").");
        if (buscarPorPlaca(v.getPlaca()) != null)
            throw new IllegalArgumentException("Ya existe un vehículo con placa " + v.getPlaca());

        flota[cantidad] = v;
        cantidad++;
        System.out.println("  ✔ Vehículo agregado: " + v.getPlaca());
    }

    // ── Buscar por placa ──────────────────────────────────────────────────────

    /**
     * Búsqueda lineal por placa (O(n)).
     * @return Vehiculo encontrado o null si no existe.
     */
    public Vehiculo buscarPorPlaca(String placa) {
        for (int i = 0; i < cantidad; i++) {
            if (flota[i].getPlaca().equalsIgnoreCase(placa))
                return flota[i];
        }
        return null;
    }

    // ── Ordenar por autonomía (Insertion Sort) ────────────────────────────────

    /**
     * Ordena el array ascendentemente por autonomía usando Insertion Sort.
     * Se elige Insertion Sort por ser estable y eficiente para flotas pequeñas.
     */
    public void ordenarPorAutonomia() {
        for (int i = 1; i < cantidad; i++) {
            Vehiculo llave = flota[i];
            int j = i - 1;
            while (j >= 0 && flota[j].getAutonomiaKm() > llave.getAutonomiaKm()) {
                flota[j + 1] = flota[j];
                j--;
            }
            flota[j + 1] = llave;
        }
        System.out.println("  ✔ Inventario ordenado por autonomía.");
    }

    // ── Listar ────────────────────────────────────────────────────────────────

    public void listar() {
        System.out.println("── Inventario AutoCar (" + cantidad + " vehículos) ──────────────");
        for (int i = 0; i < cantidad; i++) {
            System.out.printf("  %2d. %s%n", (i + 1), flota[i]);
        }
    }

    public int getCantidad() { return cantidad; }
}
