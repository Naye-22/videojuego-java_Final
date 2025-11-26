/**
 * ENUMERACIÓN: RarezaObjeto
 * Archivo: RarezaObjeto.java
 *
 * Representa los diferentes niveles de rareza de objetos en "Legends of Aether"
 * Cada rareza tiene una probabilidad de obtención y describe su valor en el juego
 *
 * CONCEPTOS POO APLICADOS:
 * - Enumeración avanzada con campos adicionales
 * - Encapsulamiento (atributos privados)
 * - Métodos públicos para consultar información
 */

public enum RarezaObjeto {

    // ============================================
    // VALORES DE LA ENUMERACIÓN
    // ============================================
    // Cada valor incluye: probabilidad, descripcionValor, multiplicadorPoder, color

    COMUN(
            60.0,  // 60% de probabilidad
            "Objetos básicos y abundantes encontrados frecuentemente en Aether. " +
                    "Aunque comunes, estos objetos son esenciales para la supervivencia " +
                    "de cualquier aventurero. Proporcionan beneficios modestos pero confiables. " +
                    "Perfectos para principiantes y situaciones cotidianas.",
            1.0,   // Multiplicador de poder (normal)
            "⚪"   // Emoji/Color representativo
    ),

    POCO_COMUN(
            25.0,  // 25% de probabilidad
            "Objetos de calidad superior fabricados por artesanos competentes. " +
                    "Estos objetos son notablemente mejores que los comunes y pueden " +
                    "marcar la diferencia en combates difíciles. Los aventureros experimentados " +
                    "buscan activamente este tipo de equipo para mejorar sus capacidades.",
            1.5,   // 50% más efectivo que común
            "🟢"
    ),

    RARO(
            10.0,  // 10% de probabilidad
            "Objetos excepcionales imbuidos con magia menor. Encontrar un objeto " +
                    "raro es motivo de celebración. Estos tesoros proporcionan ventajas " +
                    "significativas y suelen tener propiedades especiales. Solo los " +
                    "aventureros dedicados logran reunir una colección de objetos raros.",
            2.0,   // 2x más efectivo que común
            "🔵"
    ),

    EPICO(
            4.0,   // 4% de probabilidad
            "Artefactos poderosos creados por maestros legendarios o encantados " +
                    "con magia antigua. Los objetos épicos son extremadamente codiciados " +
                    "y pueden cambiar el curso de una batalla. Poseerlos es una marca de " +
                    "distinción entre héroes. Sus efectos mágicos son impresionantes y únicos.",
            3.0,   // 3x más efectivo que común
            "🟣"
    ),

    LEGENDARIO(
            0.9,   // 0.9% de probabilidad
            "Reliquias de poder incalculable mencionadas en antiguas profecías. " +
                    "Los objetos legendarios son obras maestras únicas que han cambiado " +
                    "el destino de reinos enteros. Encontrar uno es el sueño de todo " +
                    "aventurero. Sus capacidades desafían la comprensión y otorgan poder " +
                    "comparable al de los dioses menores. Solo los más grandes héroes " +
                    "son dignos de blandir tales maravillas.",
            5.0,   // 5x más efectivo que común
            "🟠"
    ),

    MITICO(
            0.1,   // 0.1% de probabilidad
            "Objetos de origen divino que trascienden la realidad mortal. Los " +
                    "artefactos míticos son tan raros que muchos creen que son solo leyendas. " +
                    "Forjados por los propios dioses o nacidos del núcleo de Aether mismo, " +
                    "estos objetos contienen poder absoluto. Poseer uno es un honor supremo " +
                    "y una responsabilidad terrible. Su mera existencia puede alterar el " +
                    "balance del mundo. Aquellos bendecidos con tales tesoros están " +
                    "destinados a ser recordados por toda la eternidad.",
            10.0,  // 10x más efectivo que común
            "🔴"
    );


    // ============================================
    // ATRIBUTOS PRIVADOS (ENCAPSULAMIENTO)
    // ============================================

    private final double probabilidadObtencion;  // En porcentaje (0-100)
    private final String descripcionValor;
    private final double multiplicadorPoder;
    private final String emoji;


    // ============================================
    // CONSTRUCTOR PRIVADO
    // ============================================

    /**
     * Constructor del enum RarezaObjeto
     *
     * @param probabilidadObtencion Probabilidad de obtener este tipo (0-100%)
     * @param descripcionValor Descripción del valor y significado del objeto
     * @param multiplicadorPoder Factor de efectividad comparado con común
     * @param emoji Representación visual de la rareza
     */
    private RarezaObjeto(double probabilidadObtencion, String descripcionValor,
                         double multiplicadorPoder, String emoji) {
        this.probabilidadObtencion = probabilidadObtencion;
        this.descripcionValor = descripcionValor;
        this.multiplicadorPoder = multiplicadorPoder;
        this.emoji = emoji;
    }


    // ============================================
    // MÉTODOS PÚBLICOS (GETTERS)
    // ============================================

    /**
     * Obtiene la probabilidad de obtención
     * @return Probabilidad en porcentaje
     */
    public double getProbabilidadObtencion() {
        return probabilidadObtencion;
    }

    /**
     * Obtiene la descripción del valor del objeto
     * @return Descripción narrativa
     */
    public String getDescripcionValor() {
        return descripcionValor;
    }

    /**
     * Obtiene el multiplicador de poder
     * @return Factor multiplicador
     */
    public double getMultiplicadorPoder() {
        return multiplicadorPoder;
    }

    /**
     * Obtiene el emoji representativo
     * @return Emoji/símbolo
     */
    public String getEmoji() {
        return emoji;
    }


    // ============================================
    // MÉTODOS ADICIONALES
    // ============================================

    /**
     * Muestra toda la información de la rareza en consola
     */
    public void mostrarInformacion() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("  " + emoji + " " + this.name());
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.println("  PROBABILIDAD DE OBTENCIÓN:");
        System.out.println("  └─ " + probabilidadObtencion + "% " +
                obtenerBarraProbabilidad());
        System.out.println("\n  MULTIPLICADOR DE PODER:");
        System.out.println("  └─ " + multiplicadorPoder + "x (vs objetos comunes)");
        System.out.println("\n╠════════════════════════════════════════════════════╣");
        System.out.println("  DESCRIPCIÓN DEL VALOR:");

        // Dividir la descripción en líneas
        String[] palabras = descripcionValor.split(" ");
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
     * Crea una barra visual de la probabilidad
     */
    private String obtenerBarraProbabilidad() {
        int barras = (int)(probabilidadObtencion / 10);
        if (barras == 0 && probabilidadObtencion > 0) barras = 1;

        StringBuilder barra = new StringBuilder("[");
        for (int i = 0; i < 10; i++) {
            if (i < barras) {
                barra.append("█");
            } else {
                barra.append("░");
            }
        }
        barra.append("]");
        return barra.toString();
    }

    /**
     * Obtiene un resumen breve de la rareza
     */
    public String obtenerResumen() {
        return emoji + " " + this.name() + " (" + probabilidadObtencion + "%)";
    }

    /**
     * Determina el color ANSI para terminal (opcional)
     */
    public String obtenerCodigoColor() {
        switch (this) {
            case COMUN:
                return "\u001B[37m";      // Blanco
            case POCO_COMUN:
                return "\u001B[32m";      // Verde
            case RARO:
                return "\u001B[34m";      // Azul
            case EPICO:
                return "\u001B[35m";      // Magenta
            case LEGENDARIO:
                return "\u001B[33m";      // Amarillo
            case MITICO:
                return "\u001B[31m";      // Rojo
            default:
                return "\u001B[0m";       // Reset
        }
    }

    /**
     * Compara esta rareza con otra
     */
    public void compararCon(RarezaObjeto otra) {
        System.out.println("\n========== COMPARACIÓN DE RAREZAS ==========");
        System.out.println(this.name() + " VS " + otra.name());
        System.out.println("============================================");

        System.out.printf("Probabilidad: %5.1f%%  |  %5.1f%%  %s\n",
                this.probabilidadObtencion, otra.probabilidadObtencion,
                this.probabilidadObtencion > otra.probabilidadObtencion ? "← (más común)" :
                        this.probabilidadObtencion < otra.probabilidadObtencion ? "→ (más común)" : "=");

        System.out.printf("Poder:        %5.1fx   |  %5.1fx   %s\n",
                this.multiplicadorPoder, otra.multiplicadorPoder,
                this.multiplicadorPoder > otra.multiplicadorPoder ? "← (más poderoso)" :
                        this.multiplicadorPoder < otra.multiplicadorPoder ? "→ (más poderoso)" : "=");

        System.out.println("============================================\n");
    }

    /**
     * Método estático: Muestra todas las rarezas disponibles
     */
    public static void mostrarTodasLasRarezas() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║         SISTEMA DE RAREZA DE OBJETOS              ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        for (RarezaObjeto rareza : RarezaObjeto.values()) {
            rareza.mostrarInformacion();
        }
    }

    /**
     * Método estático: Muestra un resumen rápido de todas las rarezas
     */
    public static void mostrarResumenRapido() {
        System.out.println("\n========== TABLA DE RAREZAS ==========");
        System.out.printf("%-15s | %-13s | %-8s\n", "RAREZA", "PROBABILIDAD", "PODER");
        System.out.println("----------------------------------------------");

        for (RarezaObjeto rareza : RarezaObjeto.values()) {
            System.out.printf("%-15s | %s %7.2f%%   | %6.1fx\n",
                    rareza.emoji + " " + rareza.name(),
                    rareza.obtenerBarraProbabilidad(),
                    rareza.probabilidadObtencion,
                    rareza.multiplicadorPoder
            );
        }

        System.out.println("==========================================");
        System.out.println("NOTA: Las probabilidades suman 100%\n");
    }

    /**
     * Método estático: Genera una rareza aleatoria basada en probabilidades
     * Este método es FUNDAMENTAL para el sistema de loot del juego
     *
     * @return RarezaObjeto generada aleatoriamente
     */
    public static RarezaObjeto generarRarezaAleatoria() {
        double numeroAleatorio = Math.random() * 100;  // 0-100
        double acumulado = 0;

        // Iterar sobre las rarezas en orden (de más común a más raro)
        for (RarezaObjeto rareza : RarezaObjeto.values()) {
            acumulado += rareza.probabilidadObtencion;
            if (numeroAleatorio <= acumulado) {
                return rareza;
            }
        }

        // Fallback (no debería ocurrir si las probabilidades suman 100)
        return COMUN;
    }

    /**
     * Método estático: Genera una rareza con suerte aumentada
     * Útil para cofres especiales o eventos de bonificación
     *
     * @param multiplicadorSuerte Factor de suerte (1.0 = normal, 2.0 = doble suerte)
     * @return RarezaObjeto con probabilidades ajustadas
     */
    public static RarezaObjeto generarRarezaConSuerte(double multiplicadorSuerte) {
        if (multiplicadorSuerte <= 0) multiplicadorSuerte = 1.0;

        double numeroAleatorio = Math.random() * 100;

        // Ajustar las probabilidades según la suerte
        // A mayor suerte, más probabilidad de objetos raros
        double ajuste = (100 - numeroAleatorio) * (multiplicadorSuerte - 1);
        numeroAleatorio -= ajuste;

        if (numeroAleatorio < 0) numeroAleatorio = 0;

        double acumulado = 0;
        for (RarezaObjeto rareza : RarezaObjeto.values()) {
            acumulado += rareza.probabilidadObtencion;
            if (numeroAleatorio <= acumulado) {
                return rareza;
            }
        }

        return COMUN;
    }

    /**
     * Método estático: Obtiene una rareza garantizada según nivel mínimo
     * Útil para recompensas de jefe o misiones importantes
     *
     * @param rarezaMinima Rareza mínima garantizada
     * @return RarezaObjeto (mínimo la especificada)
     */
    public static RarezaObjeto generarRarezaMinima(RarezaObjeto rarezaMinima) {
        RarezaObjeto generada = generarRarezaAleatoria();

        // Si la generada es menor que la mínima, usar la mínima
        if (generada.ordinal() < rarezaMinima.ordinal()) {
            return rarezaMinima;
        }

        return generada;
    }

    /**
     * Verifica si esta rareza es más rara que otra
     *
     * @param otra Otra rareza a comparar
     * @return true si esta es más rara (menor probabilidad)
     */
    public boolean esMasRaraQue(RarezaObjeto otra) {
        return this.probabilidadObtencion < otra.probabilidadObtencion;
    }

    /**
     * Calcula el valor en oro del objeto según su rareza
     *
     * @param valorBase Valor base del objeto
     * @return Valor ajustado por rareza
     */
    public int calcularValorOro(int valorBase) {
        return (int)(valorBase * multiplicadorPoder);
    }

    /**
     * Método estático: Muestra estadísticas de probabilidad
     * Útil para testing y balanceo
     */
    public static void mostrarEstadisticasProbabilidad() {
        System.out.println("\n========== ESTADÍSTICAS DE PROBABILIDAD ==========");
        System.out.println("Simulando 1000 drops de objetos...\n");

        // Contador para cada rareza
        int[] contadores = new int[RarezaObjeto.values().length];

        // Simular 1000 drops
        for (int i = 0; i < 1000; i++) {
            RarezaObjeto generada = generarRarezaAleatoria();
            contadores[generada.ordinal()]++;
        }

        // Mostrar resultados
        System.out.printf("%-15s | %-10s | %-10s | %-10s\n",
                "RAREZA", "ESPERADO", "OBTENIDO", "DIFERENCIA");
        System.out.println("----------------------------------------------------------");

        for (RarezaObjeto rareza : RarezaObjeto.values()) {
            double esperado = rareza.probabilidadObtencion * 10;  // De 1000
            int obtenido = contadores[rareza.ordinal()];
            double diferencia = obtenido - esperado;

            System.out.printf("%-15s | %7.1f    | %7d    | %+7.1f\n",
                    rareza.emoji + " " + rareza.name(),
                    esperado,
                    obtenido,
                    diferencia
            );
        }

        System.out.println("==================================================\n");
    }
}
