/**

 * Representa los diferentes tipos de criaturas enemigas en "Legends of Aether"
 * Cada tipo tiene un nivel de amenaza y un comportamiento característico

 * CONCEPTOS POO APLICADOS:
 * - Enumeración avanzada con campos adicionales
 * - Encapsulamiento (atributos privados)
 * - Métodos públicos para consultar información
 */

public enum TipoCriatura {

    // ============================================
    // VALORES DE LA ENUMERACIÓN
    // ============================================
    // Cada valor incluye: nivelAmenaza, descripcionComportamiento, vidaBase, ataqueBase, defensaBase, expOtorgada

    GOBLIN(
            "Baja",
            "Criatura cobarde y astuta que ataca en grupos. Los goblins prefieren " +
                    "emboscadas y huyen cuando están en desventaja. Aunque individualmente " +
                    "débiles, en manada pueden ser peligrosos. Portan armas toscas y " +
                    "ocasionalmente lanzan piedras desde la distancia.",
            40,   // Vida base
            8,    // Ataque base
            3,    // Defensa base
            25    // Experiencia otorgada
    ),

    LOBO_SALVAJE(
            "Media",
            "Depredador ágil y feroz que caza en manadas coordinadas. Los lobos " +
                    "atacan con velocidad y precisión, buscando flanquear a sus presas. " +
                    "Su mordida es devastadora y pueden derribar oponentes más grandes. " +
                    "Especialmente peligrosos al anochecer cuando su instinto se agudiza.",
            60,   // Vida base
            12,   // Ataque base
            5,    // Defensa base
            35    // Experiencia otorgada
    ),

    ESQUELETO_GUERRERO(
            "Media-Alta",
            "Restos animados de antiguos guerreros caídos. Estos esqueletos conservan " +
                    "parte de sus habilidades de combate pasadas. No sienten miedo ni dolor, " +
                    "atacando incansablemente hasta ser destruidos. Portan armas oxidadas " +
                    "pero aún mortales. Su debilidad es su fragilidad ante golpes contundentes.",
            70,   // Vida base
            15,   // Ataque base
            8,    // Defensa base
            45    // Experiencia otorgada
    ),

    ORCO_BERSERKER(
            "Alta",
            "Guerrero brutal de inmensa fuerza física. Los orcos berserkers entran " +
                    "en frenesí durante el combate, volviéndose más peligrosos cuanto más " +
                    "heridos están. Blandir enormes armas de guerra y su resistencia es " +
                    "legendaria. Prefieren el combate directo y desprecian la cobardía.",
            100,  // Vida base
            20,   // Ataque base
            12,   // Defensa base
            60    // Experiencia otorgada
    ),

    DRAGON_JOVEN(
            "Muy Alta",
            "Criatura majestuosa y mortífera, incluso en su juventud. Los dragones " +
                    "jóvenes pueden exhalar fuego devastador y sus escamas proporcionan " +
                    "excelente protección. Poseen inteligencia superior y pueden usar " +
                    "tácticas complejas. Vuelan ágilmente y atacan desde múltiples ángulos. " +
                    "Enfrentarlos es una prueba para los más valientes.",
            150,  // Vida base
            30,   // Ataque base
            18,   // Defensa base
            100   // Experiencia otorgada
    ),

    DEMONIO_MENOR(
            "Crítica",
            "Entidad infernal invocada desde dimensiones oscuras. Los demonios menores " +
                    "corrompen todo a su alrededor con energía maligna. Pueden teletransportarse " +
                    "cortas distancias y lanzar proyectiles de energía oscura. Su presencia " +
                    "debilita la voluntad de los mortales. Solo los héroes más poderosos " +
                    "deberían enfrentarlos. Su derrota requiere tanto fuerza como astucia.",
            120,  // Vida base
            28,   // Ataque base
            15,   // Defensa base
            80    // Experiencia otorgada
    );


    // ============================================
    // ATRIBUTOS PRIVADOS (ENCAPSULAMIENTO)
    // ============================================

    private final String nivelAmenaza;
    private final String descripcionComportamiento;
    private final int vidaBase;
    private final int ataqueBase;
    private final int defensaBase;
    private final int experienciaOtorgada;


    // ============================================
    // CONSTRUCTOR PRIVADO
    // ============================================

    /**
     * Constructor del enum TipoCriatura
     *
     * @param nivelAmenaza Nivel de peligrosidad (Baja, Media, Alta, etc.)
     * @param descripcionComportamiento Descripción narrativa del comportamiento
     * @param vidaBase Puntos de vida base
     * @param ataqueBase Poder de ataque base
     * @param defensaBase Capacidad defensiva base
     * @param experienciaOtorgada Experiencia que otorga al ser derrotada
     */
    private TipoCriatura(String nivelAmenaza, String descripcionComportamiento,
                         int vidaBase, int ataqueBase, int defensaBase,
                         int experienciaOtorgada) {
        this.nivelAmenaza = nivelAmenaza;
        this.descripcionComportamiento = descripcionComportamiento;
        this.vidaBase = vidaBase;
        this.ataqueBase = ataqueBase;
        this.defensaBase = defensaBase;
        this.experienciaOtorgada = experienciaOtorgada;
    }


    // ============================================
    // MÉTODOS PÚBLICOS (GETTERS)
    // ============================================

    /**
     * Obtiene el nivel de amenaza de la criatura
     * @return Nivel de amenaza
     */
    public String getNivelAmenaza() {
        return nivelAmenaza;
    }

    /**
     * Obtiene la descripción del comportamiento
     * @return Descripción narrativa del comportamiento
     */
    public String getDescripcionComportamiento() {
        return descripcionComportamiento;
    }

    /**
     * Obtiene la vida base de la criatura
     * @return Puntos de vida base
     */
    public int getVidaBase() {
        return vidaBase;
    }

    /**
     * Obtiene el ataque base de la criatura
     * @return Poder de ataque base
     */
    public int getAtaqueBase() {
        return ataqueBase;
    }

    /**
     * Obtiene la defensa base de la criatura
     * @return Capacidad defensiva base
     */
    public int getDefensaBase() {
        return defensaBase;
    }

    /**
     * Obtiene la experiencia otorgada al derrotar la criatura
     * @return Puntos de experiencia
     */
    public int getExperienciaOtorgada() {
        return experienciaOtorgada;
    }


    // ============================================
    // MÉTODOS ADICIONALES
    // ============================================

    /**
     * Muestra toda la información de la criatura en consola
     */
    public void mostrarInformacion() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("  💀 " + this.name().replace("_", " "));
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.println("  ⚠️  NIVEL DE AMENAZA: " + nivelAmenaza);
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.println("  ESTADÍSTICAS:");
        System.out.println("  ├─ Vida:    " + vidaBase + " HP");
        System.out.println("  ├─ Ataque:  " + ataqueBase);
        System.out.println("  ├─ Defensa: " + defensaBase);
        System.out.println("  └─ EXP:     " + experienciaOtorgada + " puntos");
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.println("  COMPORTAMIENTO:");

        // Dividir la descripción en líneas
        String[] palabras = descripcionComportamiento.split(" ");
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
     * Obtiene un resumen breve de la criatura
     * @return String con formato resumido
     */
    public String obtenerResumen() {
        return this.name() + " [" + nivelAmenaza + "] - " + experienciaOtorgada + " EXP";
    }

    /**
     * Determina el color/emoji según el nivel de amenaza
     * @return Emoji representativo
     */
    public String obtenerEmojiAmenaza() {
        switch (nivelAmenaza) {
            case "Baja":
                return "🟢";
            case "Media":
                return "🟡";
            case "Media-Alta":
                return "🟠";
            case "Alta":
                return "🔴";
            case "Muy Alta":
                return "🟣";
            case "Crítica":
                return "⚫";
            default:
                return "⚪";
        }
    }

    /**
     * Método estático: Muestra todas las criaturas disponibles
     */
    public static void mostrarTodasLasCriaturas() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║        BESTIARIO DE LEGENDS OF AETHER             ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        for (TipoCriatura tipo : TipoCriatura.values()) {
            tipo.mostrarInformacion();
        }
    }

    /**
     * Método estático: Muestra un resumen rápido de todas las criaturas
     */
    public static void mostrarResumenRapido() {
        System.out.println("\n========== BESTIARIO RÁPIDO ==========");
        System.out.printf("%-20s | %-12s | V:%3s A:%2s D:%2s | EXP:%3s\n",
                "CRIATURA", "AMENAZA", "HP", "ATK", "DEF", "XP");
        System.out.println("----------------------------------------------------------------------");

        for (TipoCriatura tipo : TipoCriatura.values()) {
            String nombre = tipo.name().replace("_", " ");
            System.out.printf("%-20s | %s %-10s | V:%3d A:%2d D:%2d | EXP:%3d\n",
                    nombre,
                    tipo.obtenerEmojiAmenaza(),
                    tipo.nivelAmenaza,
                    tipo.vidaBase,
                    tipo.ataqueBase,
                    tipo.defensaBase,
                    tipo.experienciaOtorgada
            );
        }
        System.out.println("======================================\n");
    }

    /**
     * Compara esta criatura con otra
     * @param otra Otra criatura a comparar
     */
    public void compararCon(TipoCriatura otra) {
        System.out.println("\n========== COMPARACIÓN DE CRIATURAS ==========");
        System.out.println(this.name() + " VS " + otra.name());
        System.out.println("==============================================");

        System.out.printf("Amenaza:     %-12s | %-12s\n", this.nivelAmenaza, otra.nivelAmenaza);
        System.out.printf("Vida:        %3d HP       | %3d HP       %s\n",
                this.vidaBase, otra.vidaBase,
                this.vidaBase > otra.vidaBase ? "←" : this.vidaBase < otra.vidaBase ? "→" : "=");
        System.out.printf("Ataque:      %3d          | %3d          %s\n",
                this.ataqueBase, otra.ataqueBase,
                this.ataqueBase > otra.ataqueBase ? "←" : this.ataqueBase < otra.ataqueBase ? "→" : "=");
        System.out.printf("Defensa:     %3d          | %3d          %s\n",
                this.defensaBase, otra.defensaBase,
                this.defensaBase > otra.defensaBase ? "←" : this.defensaBase < otra.defensaBase ? "→" : "=");
        System.out.printf("Recompensa:  %3d EXP      | %3d EXP      %s\n",
                this.experienciaOtorgada, otra.experienciaOtorgada,
                this.experienciaOtorgada > otra.experienciaOtorgada ? "←" :
                        this.experienciaOtorgada < otra.experienciaOtorgada ? "→" : "=");
        System.out.println("==============================================\n");
    }

    /**
     * Obtiene una criatura aleatoria
     * @return TipoCriatura aleatorio
     */
    public static TipoCriatura obtenerCriaturaAleatoria() {
        TipoCriatura[] criaturas = TipoCriatura.values();
        int indiceAleatorio = (int)(Math.random() * criaturas.length);
        return criaturas[indiceAleatorio];
    }

    /**
     * Obtiene una criatura según el nivel del jugador
     * @param nivelJugador Nivel actual del jugador
     * @return TipoCriatura apropiada para el nivel
     */
    public static TipoCriatura obtenerCriaturaSegunNivel(int nivelJugador) {
        if (nivelJugador <= 2) {
            return GOBLIN;
        } else if (nivelJugador <= 4) {
            return Math.random() < 0.5 ? GOBLIN : LOBO_SALVAJE;
        } else if (nivelJugador <= 6) {
            return Math.random() < 0.5 ? LOBO_SALVAJE : ESQUELETO_GUERRERO;
        } else if (nivelJugador <= 8) {
            return Math.random() < 0.5 ? ESQUELETO_GUERRERO : ORCO_BERSERKER;
        } else if (nivelJugador <= 10) {
            return Math.random() < 0.5 ? ORCO_BERSERKER : DRAGON_JOVEN;
        } else {
            return Math.random() < 0.7 ? DRAGON_JOVEN : DEMONIO_MENOR;
        }
    }
}