/**

 * Representa los diferentes tipos de personajes jugables en "Legends of Aether"
 * Cada tipo tiene características únicas que definen su estilo de juego

 * CONCEPTOS POO APLICADOS:
 * - Enumeración avanzada con campos adicionales
 * - Encapsulamiento (atributos privados)
 * - Métodos públicos para consultar información
 */

public enum TipoPersonaje {

    // ============================================
    // VALORES DE LA ENUMERACIÓN
    // ============================================
    // Cada valor incluye: rol, descripción, vidaBase, energiaBase, ataqueBase, defensaBase

    GUERRERO(
            "Tanque de Batalla",
            "Maestro del combate cuerpo a cuerpo. El Guerrero es un tanque imparable " +
                    "que lidera la carga en batalla. Con su armadura pesada y espada legendaria, " +
                    "puede resistir enormes cantidades de daño mientras protege a sus aliados. " +
                    "Ideal para jugadores que prefieren el combate directo y la resistencia.",
            150,  // Vida base alta
            50,   // Energía base baja
            20,   // Ataque moderado
            15    // Defensa alta
    ),

    MAGO(
            "Maestro Arcano",
            "Dominador de las artes místicas y la magia elemental. El Mago canaliza " +
                    "el poder de Aether para lanzar devastadores hechizos a distancia. Aunque " +
                    "físicamente frágil, su poder mágico es inigualable. Perfecto para jugadores " +
                    "estratégicos que prefieren eliminar enemigos desde la distancia.",
            80,   // Vida base baja
            120,  // Energía base muy alta
            30,   // Ataque alto
            5     // Defensa muy baja
    ),

    ARQUERO(
            "Cazador Silencioso",
            "Experto en combate a distancia con precisión mortal. El Arquero combina " +
                    "velocidad, agilidad y puntería perfecta. Puede atacar desde las sombras " +
                    "y moverse rápidamente por el campo de batalla. Ideal para jugadores que " +
                    "valoran la movilidad y los ataques críticos devastadores.",
            100,  // Vida base moderada
            80,   // Energía base moderada
            25,   // Ataque moderado-alto
            10    // Defensa moderada-baja
    ),

    ASESINO(
            "Sombra Mortal",
            "Especialista en ataques rápidos y sigilosos. El Asesino se mueve como " +
                    "una sombra, apareciendo y desapareciendo del campo de batalla. Con sus " +
                    "dagas envenenadas y habilidades de sigilo, elimina objetivos clave con " +
                    "precisión quirúrgica. Perfecto para jugadores audaces y tácticos.",
            90,   // Vida base baja-moderada
            70,   // Energía base moderada
            28,   // Ataque muy alto
            8     // Defensa baja
    );


    // ============================================
    // ATRIBUTOS PRIVADOS (ENCAPSULAMIENTO)
    // ============================================

    private final String rol;
    private final String descripcion;
    private final int vidaBase;
    private final int energiaBase;
    private final int ataqueBase;
    private final int defensaBase;


    // ============================================
    // CONSTRUCTOR PRIVADO
    // ============================================
    // Los constructores de enums son siempre privados

    /**
     * Constructor del enum TipoPersonaje
     * Se ejecuta automáticamente para cada valor de la enumeración
     *
     * @param rol Rol del personaje en combate
     * @param descripcion Descripción narrativa del estilo de juego
     * @param vidaBase Puntos de vida iniciales
     * @param energiaBase Puntos de energía iniciales
     * @param ataqueBase Poder de ataque base
     * @param defensaBase Capacidad defensiva base
     */
    private TipoPersonaje(String rol, String descripcion, int vidaBase,
                          int energiaBase, int ataqueBase, int defensaBase) {
        this.rol = rol;
        this.descripcion = descripcion;
        this.vidaBase = vidaBase;
        this.energiaBase = energiaBase;
        this.ataqueBase = ataqueBase;
        this.defensaBase = defensaBase;
    }


    // ============================================
    // MÉTODOS PÚBLICOS (GETTERS)
    // ============================================

    /**
     * Obtiene el rol del personaje
     * @return El rol en combate
     */
    public String getRol() {
        return rol;
    }

    /**
     * Obtiene la descripción completa del estilo de juego
     * @return Descripción narrativa
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Obtiene la vida base del personaje
     * @return Puntos de vida iniciales
     */
    public int getVidaBase() {
        return vidaBase;
    }

    /**
     * Obtiene la energía base del personaje
     * @return Puntos de energía iniciales
     */
    public int getEnergiaBase() {
        return energiaBase;
    }

    /**
     * Obtiene el ataque base del personaje
     * @return Poder de ataque inicial
     */
    public int getAtaqueBase() {
        return ataqueBase;
    }

    /**
     * Obtiene la defensa base del personaje
     * @return Capacidad defensiva inicial
     */
    public int getDefensaBase() {
        return defensaBase;
    }


    // ============================================
    // MÉTODOS ADICIONALES
    // ============================================

    /**
     * Muestra toda la información del tipo de personaje en consola
     * Útil para que el jugador vea las características antes de elegir
     */
    public void mostrarInformacion() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("  " + this.name() + " - " + rol);
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.println("  ESTADÍSTICAS BASE:");
        System.out.println("  ├─ Vida:    " + vidaBase + " HP");
        System.out.println("  ├─ Energía: " + energiaBase + " EP");
        System.out.println("  ├─ Ataque:  " + ataqueBase);
        System.out.println("  └─ Defensa: " + defensaBase);
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.println("  DESCRIPCIÓN:");

        // Dividir la descripción en líneas de máximo 50 caracteres
        String[] palabras = descripcion.split(" ");
        StringBuilder linea = new StringBuilder("  ");

        for (String palabra : palabras) {
            if (linea.length() + palabra.length() > 50) {
                System.out.println(linea.toString());
                linea = new StringBuilder("  " + palabra + " ");
            } else {
                linea.append(palabra).append(" ");
            }
        }
        System.out.println(linea.toString());
        System.out.println("╚════════════════════════════════════════════════════╝\n");
    }

    /**
     * Obtiene una representación resumida del tipo de personaje
     * @return String con formato: "GUERRERO (Tanque de Batalla)"
     */
    public String obtenerResumen() {
        return this.name() + " (" + rol + ")";
    }

    /**
     * Compara las estadísticas con otro tipo de personaje
     * @param otro El otro tipo de personaje a comparar
     */
    public void compararCon(TipoPersonaje otro) {
        System.out.println("\n========== COMPARACIÓN ==========");
        System.out.println(this.name() + " VS " + otro.name());
        System.out.println("=================================");

        System.out.printf("Vida:    %3d  |  %3d  %s\n",
                this.vidaBase, otro.vidaBase,
                this.vidaBase > otro.vidaBase ? "←" : this.vidaBase < otro.vidaBase ? "→" : "=");

        System.out.printf("Energía: %3d  |  %3d  %s\n",
                this.energiaBase, otro.energiaBase,
                this.energiaBase > otro.energiaBase ? "←" : this.energiaBase < otro.energiaBase ? "→" : "=");

        System.out.printf("Ataque:  %3d  |  %3d  %s\n",
                this.ataqueBase, otro.ataqueBase,
                this.ataqueBase > otro.ataqueBase ? "←" : this.ataqueBase < otro.ataqueBase ? "→" : "=");

        System.out.printf("Defensa: %3d  |  %3d  %s\n",
                this.defensaBase, otro.defensaBase,
                this.defensaBase > otro.defensaBase ? "←" : this.defensaBase < otro.defensaBase ? "→" : "=");

        System.out.println("=================================\n");
    }

    /**
     * Método estático para mostrar todos los tipos disponibles
     */
    public static void mostrarTodosLosTipos() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║     TIPOS DE PERSONAJE DISPONIBLES EN AETHER      ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        // Iterar sobre todos los valores del enum
        for (TipoPersonaje tipo : TipoPersonaje.values()) {
            tipo.mostrarInformacion();
        }
    }

    /**
     * Método estático para obtener un resumen rápido de todos los tipos
     */
    public static void mostrarResumenRapido() {
        System.out.println("\n========== RESUMEN DE CLASES ==========");
        for (TipoPersonaje tipo : TipoPersonaje.values()) {
            System.out.printf("%-10s | %-20s | V:%3d E:%3d A:%2d D:%2d\n",
                    tipo.name(),
                    tipo.rol,
                    tipo.vidaBase,
                    tipo.energiaBase,
                    tipo.ataqueBase,
                    tipo.defensaBase
            );
        }
        System.out.println("=======================================\n");
    }
}