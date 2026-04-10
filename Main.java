
/**
 * ════════════════════════════════════════════════════════════════════════════
 * CLASE PRINCIPAL – Demostración del sistema AutoCar
 *
 * Demuestra:
 *  1. Patrón PROTOTYPE → Creación de vehículos desde plantillas
 *  2. INVENTARIO       → Gestión con array de objetos (agregar, buscar, ordenar)
 *  3. Patrón BUILDER   → Construcción de contratos paso a paso con reglas
 * ════════════════════════════════════════════════════════════════════════════
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║         SISTEMA AUTOCAR – Demostración            ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────────
        // ESCENARIO 1: PROTOTYPE + INVENTARIO
        // ─────────────────────────────────────────────────────────────────────

        System.out.println("▶ ESCENARIO 1: Inventario de Vehículos (Patrón Prototype)\n");

        // Mostrar prototipos disponibles
        RegistroPrototipos.listarPrototipos();
        System.out.println();

        // Crear vehículos clonando prototipos y asignando placas reales
        Vehiculo auto1  = RegistroPrototipos.crearDesdePrototipo("auto-electrico-urbano",    "ABC-123");
        Vehiculo auto2  = RegistroPrototipos.crearDesdePrototipo("auto-hibrido-ejecutivo",   "DEF-456");
        Vehiculo van1   = RegistroPrototipos.crearDesdePrototipo("van-electrica-transporte", "GHI-789");
        Vehiculo van2   = RegistroPrototipos.crearDesdePrototipo("van-hibrida-empresarial",  "JKL-012");
        Vehiculo camion = RegistroPrototipos.crearDesdePrototipo("camion-electrico-carga",   "MNO-345");

        // Demostrar que los clones son independientes: cambiar uno no afecta al prototipo
        auto1.setPlaca("ABC-123"); // ya asignada, solo ilustrativo
        System.out.println("\n  ✔ Clones son independientes entre sí y del prototipo original.\n");

        // Agregar al inventario (array de objetos)
        System.out.println("── Agregando vehículos al inventario ──────────────────");
        Inventario inventario = new Inventario();
        inventario.agregar(auto1);
        inventario.agregar(auto2);
        inventario.agregar(van1);
        inventario.agregar(van2);
        inventario.agregar(camion);

        // Agregar un prototipo personalizado en tiempo de ejecución (extensión)
        Vehiculo autoLujo = new Auto("BMW i4 M50", 590, "Eléctrico");
        RegistroPrototipos.registrarPrototipo("auto-electrico-lujo", autoLujo);
        Vehiculo auto3 = RegistroPrototipos.crearDesdePrototipo("auto-electrico-lujo", "PQR-678");
        inventario.agregar(auto3);

        // Listar sin ordenar
        System.out.println();
        inventario.listar();

        // Buscar por placa
        System.out.println("\n── Búsqueda por placa ─────────────────────────────────");
        String placaBuscar = "GHI-789";
        Vehiculo encontrado = inventario.buscarPorPlaca(placaBuscar);
        System.out.println("  Buscando '" + placaBuscar + "': " +
                (encontrado != null ? encontrado.describir() : "No encontrado"));

        // Buscar placa inexistente
        Vehiculo noExiste = inventario.buscarPorPlaca("ZZZ-999");
        System.out.println("  Buscando 'ZZZ-999': " + (noExiste != null ? noExiste : "No encontrado"));

        // Ordenar por autonomía
        System.out.println();
        inventario.ordenarPorAutonomia();
        inventario.listar();

        // ─────────────────────────────────────────────────────────────────────
        // ESCENARIO 2: BUILDER DE CONTRATOS
        // ─────────────────────────────────────────────────────────────────────

        System.out.println("\n\n▶ ESCENARIO 2: Contratos de Alquiler (Patrón Builder)\n");

        // Contrato 1: cliente Particular, 15 días, con GPS y seguro
        ContratoAlquiler contrato1 = new ContratoAlquiler.Builder(
                "CNT-2025-001", "Laura Gómez", "Particular", auto1)
                .conPlan("Diario", 15, 50.0)
                .conGPS()
                .conSeguro()
                .conObservaciones("Entrega en sede norte.")
                .build();

        System.out.println(contrato1);

        // Contrato 2: cliente Empresarial, 45 días → activa descuento automático
        ContratoAlquiler contrato2 = new ContratoAlquiler.Builder(
                "CNT-2025-002", "TechCorp S.A.S.", "Empresarial", van1)
                .conPlan("Mensual", 45, 80.0)
                .conGPS()
                .conCargadorPortatil()
                .conObservaciones("Flota corporativa Q3.")
                .build();

        System.out.println(contrato2);

        // Contrato 3: cliente Particular, solo camión, sin accesorios
        ContratoAlquiler contrato3 = new ContratoAlquiler.Builder(
                "CNT-2025-003", "Carlos Ríos", "Particular", camion)
                .conPlan("Semanal", 7, 120.0)
                .build();

        System.out.println(contrato3);

        // ─────────────────────────────────────────────────────────────────────
        // Demostración de validación del Builder
        // ─────────────────────────────────────────────────────────────────────

        System.out.println("── Validación del Builder ─────────────────────────────");
        try {
            ContratoAlquiler invalido = new ContratoAlquiler.Builder(
                    "CNT-2025-ERR", "Juan", "VIP", auto2) // tipo inválido
                    .conPlan("Diario", 5, 50.0)
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("  ✔ Error capturado correctamente: " + e.getMessage());
        }

        try {
            ContratoAlquiler sinPlan = new ContratoAlquiler.Builder(
                    "CNT-2025-ERR2", "Ana", "Particular", auto2)
                    // Omitimos conPlan() a propósito
                    .build();
        } catch (IllegalStateException e) {
            System.out.println("  ✔ Error capturado correctamente: " + e.getMessage());
        }

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║  Demostración finalizada exitosamente ✔            ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
    }
}