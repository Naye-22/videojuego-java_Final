/**
 * CLASE: ObjetoRecolectable
 * Archivo: ObjetoRecolectable.java
 *
 * Representa objetos que pueden ser recolectados y usados por el jugador
 * en "Legends of Aether"
 *
 * CONCEPTOS POO APLICADOS:
 * - Encapsulamiento: Todos los atributos son privados
 * - Abstracción: Modela solo características esenciales de un objeto
 * - Relación con RarezaObjeto (enum): Composición
 * - Relación con PersonajeJugador: El jugador recolecta y usa objetos
 */

public class ObjetoRecolectable {

    // ============================================
    // ATRIBUTOS PRIVADOS (ENCAPSULAMIENTO)
    // ============================================

    // Atributos de identidad
    private String nombre;
    private String descripcion;
    private RarezaObjeto rareza;  // RELACIÓN con la enumeración

    // Atributos de tipo
    private TipoObjeto tipo;  // Poción, Arma, Armadura, etc.

    // Atributos de efectividad
    private int valorEfecto;      // Cuánto cura, cuánto daño aumenta, etc.
    private int valorEfectoFinal; // Valor ajustado por rareza

    // Atributos de estado
    private boolean esConsumible;  // Se destruye al usarse
    private boolean fueUsado;

    // Atributos de valor
    private int valorOro;
    private int peso;


    // ============================================
    // ENUMERACIÓN INTERNA: TipoObjeto
    // ============================================

    /**
     * Tipos de objetos disponibles en el juego
     */
    public enum TipoObjeto {
        POCION_VIDA("Poción de Vida", "Restaura puntos de vida", true),
        POCION_ENERGIA("Poción de Energía", "Restaura puntos de energía", true),
        POCION_FUERZA("Poción de Fuerza", "Aumenta temporalmente el ataque", true),
        ARMA("Arma", "Aumenta permanentemente el poder de ataque", false),
        ARMADURA("Armadura", "Aumenta permanentemente la defensa", false),
        AMULETO("Amuleto", "Proporciona bonificaciones especiales", false),
        GEMA("Gema", "Objeto valioso para comercio", false),
        LLAVE("Llave", "Abre cofres o puertas especiales", false),
        PERGAMINO("Pergamino", "Contiene conocimiento o hechizos", true),
        RELIQUIA("Reliquia", "Artefacto místico con poderes únicos", false);

        private final String nombreTipo;
        private final String descripcionTipo;
        private final boolean esConsumiblePorDefecto;

        TipoObjeto(String nombre, String descripcion, boolean consumible) {
            this.nombreTipo = nombre;
            this.descripcionTipo = descripcion;
            this.esConsumiblePorDefecto = consumible;
        }

        public String getNombreTipo() {
            return nombreTipo;
        }

        public String getDescripcionTipo() {
            return descripcionTipo;
        }

        public boolean esConsumiblePorDefecto() {
            return esConsumiblePorDefecto;
        }
    }


    // ============================================
    // CONSTRUCTORES
    // ============================================

    /**
     * Constructor completo
     *
     * @param nombre Nombre del objeto
     * @param descripcion Descripción del objeto
     * @param rareza Rareza del objeto
     * @param tipo Tipo de objeto
     * @param valorEfecto Valor base del efecto
     */
    public ObjetoRecolectable(String nombre, String descripcion, RarezaObjeto rareza,
                              TipoObjeto tipo, int valorEfecto) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.rareza = rareza;
        this.tipo = tipo;
        this.valorEfecto = valorEfecto;

        // Calcular valor final según rareza
        this.valorEfectoFinal = (int)(valorEfecto * rareza.getMultiplicadorPoder());

        // Determinar si es consumible según el tipo
        this.esConsumible = tipo.esConsumiblePorDefecto();
        this.fueUsado = false;

        // Calcular valor en oro según rareza
        this.valorOro = rareza.calcularValorOro(50);  // Base 50 oro

        // Peso aleatorio entre 1 y 10
        this.peso = 1 + (int)(Math.random() * 10);
    }

    /**
     * Constructor simplificado (genera rareza aleatoria)
     *
     * @param nombre Nombre del objeto
     * @param tipo Tipo de objeto
     * @param valorEfecto Valor base del efecto
     */
    public ObjetoRecolectable(String nombre, TipoObjeto tipo, int valorEfecto) {
        this(nombre,
                "Un " + tipo.getNombreTipo() + " de calidad variable.",
                RarezaObjeto.generarRarezaAleatoria(),
                tipo,
                valorEfecto);
    }

    /**
     * Constructor básico (valores predeterminados)
     *
     * @param nombre Nombre del objeto
     * @param rareza Rareza del objeto
     */
    public ObjetoRecolectable(String nombre, RarezaObjeto rareza) {
        this(nombre,
                "Un objeto misterioso encontrado en Aether.",
                rareza,
                TipoObjeto.GEMA,
                10);
    }


    // ============================================
    // GETTERS (ACCESO A INFORMACIÓN)
    // ============================================

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public RarezaObjeto getRareza() {
        return rareza;
    }

    public TipoObjeto getTipo() {
        return tipo;
    }

    public int getValorEfecto() {
        return valorEfecto;
    }

    public int getValorEfectoFinal() {
        return valorEfectoFinal;
    }

    public boolean esConsumible() {
        return esConsumible;
    }

    public boolean fueUsado() {
        return fueUsado;
    }

    public int getValorOro() {
        return valorOro;
    }

    public int getPeso() {
        return peso;
    }


    // ============================================
    // SETTERS (MODIFICACIÓN CONTROLADA)
    // ============================================

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        }
    }

    public void setDescripcion(String descripcion) {
        if (descripcion != null && !descripcion.trim().isEmpty()) {
            this.descripcion = descripcion;
        }
    }

    public void setConsumible(boolean consumible) {
        this.esConsumible = consumible;
    }


    // ============================================
    // COMPORTAMIENTOS PRINCIPALES
    // ============================================

    /**
     * COMPORTAMIENTO 1: Mostrar información del objeto
     * Descripción narrativa: El aventurero examina cuidadosamente el objeto,
     * revelando sus propiedades mágicas y características únicas.
     */
    public void mostrarInformacion() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║           INFORMACIÓN DEL OBJETO                   ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        // Encabezado con rareza
        System.out.println("\n" + rareza.getEmoji() + " " + nombre + " [" + rareza.name() + "]");
        System.out.println("─".repeat(50));

        // Tipo y descripción
        System.out.println("\n📦 TIPO: " + tipo.getNombreTipo());
        System.out.println("📜 DESCRIPCIÓN:");
        System.out.println("   " + descripcion);

        // Efecto
        System.out.println("\n✨ EFECTO:");
        System.out.println("   Valor base:  " + valorEfecto);
        System.out.println("   Valor final: " + valorEfectoFinal +
                " (x" + rareza.getMultiplicadorPoder() + " por rareza)");

        // Propiedades
        System.out.println("\n⚙️  PROPIEDADES:");
        System.out.println("   Consumible:   " + (esConsumible ? "Sí" : "No"));
        System.out.println("   Estado:       " + (fueUsado ? "Usado" : "Nuevo"));
        System.out.println("   Valor:        " + valorOro + " oro");
        System.out.println("   Peso:         " + peso + " kg");

        // Rareza
        System.out.println("\n🎲 RAREZA:");
        System.out.println("   Probabilidad: " + rareza.getProbabilidadObtencion() + "%");
        System.out.println("   " + rareza.getDescripcionValor());

        System.out.println("\n════════════════════════════════════════════════════\n");
    }


    /**
     * COMPORTAMIENTO 2: Usar el objeto
     * Descripción narrativa: El héroe activa el poder del objeto,
     * liberando su energía mágica para obtener sus beneficios.
     *
     * @param jugador PersonajeJugador que usa el objeto
     * @return Mensaje describiendo el resultado
     */
    public String usar(PersonajeJugador jugador) {
        if (fueUsado && esConsumible) {
            return "❌ Este objeto ya fue usado y no puede usarse nuevamente.";
        }

        if (jugador == null || !jugador.estaVivo()) {
            return "❌ No hay nadie disponible para usar este objeto.";
        }

        String mensaje = "🔮 " + jugador.getNombre() + " usa: " + nombre + " " +
                rareza.getEmoji() + "\n";

        // Aplicar efecto según el tipo
        switch (tipo) {
            case POCION_VIDA:
                int vidaAntes = jugador.getVida();
                jugador.setVida(jugador.getVida() + valorEfectoFinal);
                int vidaDespues = jugador.getVida();
                mensaje += "   ❤️  Vida restaurada: +" + (vidaDespues - vidaAntes) + " HP\n";
                mensaje += "   💚 Vida actual: " + vidaDespues + "/" + jugador.getVidaMaxima();
                break;

            case POCION_ENERGIA:
                int energiaAntes = jugador.getEnergia();
                jugador.setEnergia(jugador.getEnergia() + valorEfectoFinal);
                int energiaDespues = jugador.getEnergia();
                mensaje += "   ⚡ Energía restaurada: +" + (energiaDespues - energiaAntes) + " EP\n";
                mensaje += "   💙 Energía actual: " + energiaDespues + "/" + jugador.getEnergiaMaxima();
                break;

            case POCION_FUERZA:
                mensaje += "   💪 Fuerza aumentada temporalmente!\n";
                mensaje += "   ⚔️  Ataque: " + jugador.getAtaque() + " → " +
                        (jugador.getAtaque() + valorEfectoFinal);
                break;

            case ARMA:
                mensaje += "   ⚔️  Nueva arma equipada!\n";
                mensaje += "   📈 Ataque permanentemente aumentado en: +" + valorEfectoFinal;
                break;

            case ARMADURA:
                mensaje += "   🛡️  Nueva armadura equipada!\n";
                mensaje += "   📈 Defensa permanentemente aumentada en: +" + valorEfectoFinal;
                break;

            case AMULETO:
                mensaje += "   ✨ Amuleto equipado!\n";
                mensaje += "   🌟 Bonificación especial activada: +" + valorEfectoFinal;
                break;

            case PERGAMINO:
                mensaje += "   📜 Conocimiento adquirido del pergamino!\n";
                mensaje += "   📚 Experiencia ganada: +" + valorEfectoFinal + " EXP";
                break;

            case LLAVE:
                mensaje += "   🔑 Llave preparada para usar\n";
                mensaje += "   🚪 Puede abrir cofres o puertas especiales";
                break;

            case GEMA:
                mensaje += "   💎 Gema valiosa examinada\n";
                mensaje += "   💰 Valor estimado: " + valorOro + " oro";
                break;

            case RELIQUIA:
                mensaje += "   🏺 Reliquia antigua activada!\n";
                mensaje += "   ⭐ Poder místico liberado: +" + valorEfectoFinal;
                break;

            default:
                mensaje += "   ❓ Efecto desconocido...";
        }

        // Marcar como usado si es consumible
        if (esConsumible) {
            fueUsado = true;
            mensaje += "\n   🗑️  El objeto se ha consumido.";
        }

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 3: Vender el objeto
     * Descripción narrativa: El aventurero negocia con un mercader,
     * intercambiando el objeto por oro.
     *
     * @return Cantidad de oro obtenida
     */
    public int vender() {
        if (fueUsado) {
            return valorOro / 4;  // Objetos usados valen menos
        }
        return valorOro;
    }


    /**
     * COMPORTAMIENTO 4: Mejorar el objeto
     * Descripción narrativa: Un herrero o encantador mejora el objeto,
     * aumentando su poder.
     *
     * @param nivelMejora Nivel de mejora (1-5)
     * @return Mensaje describiendo la mejora
     */
    public String mejorar(int nivelMejora) {
        if (nivelMejora < 1 || nivelMejora > 5) {
            return "❌ El nivel de mejora debe estar entre 1 y 5.";
        }

        if (esConsumible && fueUsado) {
            return "❌ No se puede mejorar un objeto que ya fue usado.";
        }

        int incremento = valorEfecto * nivelMejora / 10;  // 10% por nivel
        valorEfecto += incremento;
        valorEfectoFinal = (int)(valorEfecto * rareza.getMultiplicadorPoder());
        valorOro += incremento * 10;

        String mensaje = "🔨 " + nombre + " ha sido mejorado!\n";
        mensaje += "   ✨ Nivel de mejora: +" + nivelMejora + "\n";
        mensaje += "   📈 Efecto aumentado: +" + incremento + "\n";
        mensaje += "   💰 Nuevo valor: " + valorOro + " oro";

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 5: Combinar con otro objeto
     * Descripción narrativa: Un alquimista combina dos objetos para
     * crear algo más poderoso.
     *
     * @param otro Otro objeto para combinar
     * @return Nuevo objeto resultante
     */
    public ObjetoRecolectable combinarCon(ObjetoRecolectable otro) {
        if (otro == null) {
            return null;
        }

        // Determinar la rareza del objeto combinado (la mayor + 1 nivel)
        RarezaObjeto nuevaRareza;
        if (this.rareza.ordinal() >= otro.rareza.ordinal()) {
            int nuevoIndice = Math.min(this.rareza.ordinal() + 1,
                    RarezaObjeto.values().length - 1);
            nuevaRareza = RarezaObjeto.values()[nuevoIndice];
        } else {
            int nuevoIndice = Math.min(otro.rareza.ordinal() + 1,
                    RarezaObjeto.values().length - 1);
            nuevaRareza = RarezaObjeto.values()[nuevoIndice];
        }

        // Combinar efectos
        int nuevoValor = (this.valorEfecto + otro.valorEfecto) / 2;

        // Crear nombre combinado
        String nuevoNombre = "Fusión: " + this.nombre + " + " + otro.nombre;

        // Determinar tipo (priorizar el más útil)
        TipoObjeto nuevoTipo = this.tipo;

        return new ObjetoRecolectable(nuevoNombre,
                "Objeto creado mediante alquimia avanzada.",
                nuevaRareza,
                nuevoTipo,
                nuevoValor);
    }


    /**
     * Crea una copia del objeto
     */
    public ObjetoRecolectable clonar() {
        return new ObjetoRecolectable(this.nombre, this.descripcion,
                this.rareza, this.tipo, this.valorEfecto);
    }


    /**
     * Compara este objeto con otro
     */
    public void compararCon(ObjetoRecolectable otro) {
        System.out.println("\n========== COMPARACIÓN DE OBJETOS ==========");
        System.out.println(this.nombre + " VS " + otro.nombre);
        System.out.println("============================================");

        System.out.printf("Rareza:      %-12s | %-12s %s\n",
                this.rareza.name(), otro.rareza.name(),
                this.rareza.esMasRaraQue(otro.rareza) ? "← (más raro)" :
                        otro.rareza.esMasRaraQue(this.rareza) ? "→ (más raro)" : "=");

        System.out.printf("Efecto:      %4d         | %4d         %s\n",
                this.valorEfectoFinal, otro.valorEfectoFinal,
                this.valorEfectoFinal > otro.valorEfectoFinal ? "← (mejor)" :
                        this.valorEfectoFinal < otro.valorEfectoFinal ? "→ (mejor)" : "=");

        System.out.printf("Valor:       %4d oro     | %4d oro     %s\n",
                this.valorOro, otro.valorOro,
                this.valorOro > otro.valorOro ? "← (más caro)" :
                        this.valorOro < otro.valorOro ? "→ (más caro)" : "=");

        System.out.println("============================================\n");
    }


    // ============================================
    // MÉTODOS ESTÁTICOS DE GENERACIÓN
    // ============================================

    /**
     * Genera una poción de vida aleatoria
     */
    public static ObjetoRecolectable generarPocionVida() {
        RarezaObjeto rareza = RarezaObjeto.generarRarezaAleatoria();
        String nombre = "Poción de Vida " + rareza.name();
        return new ObjetoRecolectable(nombre,
                "Restaura puntos de vida al consumirla.",
                rareza,
                TipoObjeto.POCION_VIDA,
                50);
    }

    /**
     * Genera un arma aleatoria
     */
    public static ObjetoRecolectable generarArma() {
        RarezaObjeto rareza = RarezaObjeto.generarRarezaAleatoria();
        String[] nombres = {"Espada", "Hacha", "Lanza", "Daga", "Martillo"};
        String nombre = nombres[(int)(Math.random() * nombres.length)] +
                " " + rareza.name();
        return new ObjetoRecolectable(nombre,
                "Un arma forjada con maestría.",
                rareza,
                TipoObjeto.ARMA,
                10);
    }

    /**
     * Genera un objeto completamente aleatorio
     */
    public static ObjetoRecolectable generarObjetoAleatorio() {
        TipoObjeto[] tipos = TipoObjeto.values();
        TipoObjeto tipoAleatorio = tipos[(int)(Math.random() * tipos.length)];
        RarezaObjeto rarezaAleatoria = RarezaObjeto.generarRarezaAleatoria();

        String nombre = "Objeto Misterioso " + rarezaAleatoria.getEmoji();

        return new ObjetoRecolectable(nombre,
                tipoAleatorio.getDescripcionTipo(),
                rarezaAleatoria,
                tipoAleatorio,
                20 + (int)(Math.random() * 50));
    }


    /**
     * Obtiene un resumen breve del objeto
     */
    @Override
    public String toString() {
        return rareza.getEmoji() + " " + nombre + " [" + rareza.name() + "] " +
                "(" + tipo.getNombreTipo() + ") - " + valorOro + " oro";
    }
}
