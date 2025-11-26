/**

 * Representa una criatura enemiga en "Legends of Aether"
 * Los personajes jugadores combaten contra estas criaturas

 * CONCEPTOS POO APLICADOS:
 * - Encapsulamiento: Todos los atributos son privados
 * - Abstracción: Modela solo características esenciales de un enemigo
 * - Relación con TipoCriatura (enum): Composición
 * - Relación con PersonajeJugador: Interacción de combate
 */

public class CriaturaEnemiga {

    // ============================================
    // ATRIBUTOS PRIVADOS (ENCAPSULAMIENTO)
    // ============================================

    // Atributos de identidad
    private String nombre;
    private TipoCriatura tipo;  // RELACIÓN con la enumeración

    // Atributos de combate
    private int vida;
    private int vidaMaxima;
    private int ataque;
    private int defensa;

    // Atributos de estado
    private boolean estaViva;
    private int nivel;

    // Atributos de posición
    private int posicionX;
    private int posicionY;

    // Atributos de comportamiento
    private boolean esAgresiva;
    private int experienciaOtorgada;


    // ============================================
    // CONSTRUCTORES
    // ============================================

    /**
     * Constructor principal: Crea una criatura con nombre personalizado
     *
     * @param nombre Nombre específico de esta criatura
     * @param tipo Tipo de criatura (del enum TipoCriatura)
     * @param nivel Nivel de la criatura (afecta estadísticas)
     */
    public CriaturaEnemiga(String nombre, TipoCriatura tipo, int nivel) {
        // Validar nombre
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = tipo.name().replace("_", " ");
        } else {
            this.nombre = nombre;
        }

        this.tipo = tipo;
        this.nivel = (nivel > 0) ? nivel : 1;
        this.estaViva = true;
        this.esAgresiva = true;

        // Inicializar estadísticas base desde el enum
        this.vidaMaxima = calcularVidaSegunNivel(tipo.getVidaBase(), this.nivel);
        this.vida = this.vidaMaxima;

        this.ataque = calcularAtaqueSegunNivel(tipo.getAtaqueBase(), this.nivel);
        this.defensa = calcularDefensaSegunNivel(tipo.getDefensaBase(), this.nivel);

        this.experienciaOtorgada = calcularExperienciaSegunNivel(tipo.getExperienciaOtorgada(), this.nivel);

        // Posición inicial aleatoria
        this.posicionX = (int)(Math.random() * 100);
        this.posicionY = (int)(Math.random() * 100);

        // Mensaje de aparición
        mostrarMensajeAparicion();
    }

    /**
     * Constructor simplificado: Crea una criatura de nivel 1
     *
     * @param nombre Nombre de la criatura
     * @param tipo Tipo de criatura
     */
    public CriaturaEnemiga(String nombre, TipoCriatura tipo) {
        this(nombre, tipo, 1);
    }

    /**
     * Constructor automático: Genera nombre y nivel aleatorio
     *
     * @param tipo Tipo de criatura
     */
    public CriaturaEnemiga(TipoCriatura tipo) {
        this(generarNombreAleatorio(tipo), tipo, generarNivelAleatorio());
    }


    // ============================================
    // MÉTODOS PRIVADOS (LÓGICA INTERNA)
    // ============================================

    /**
     * Calcula la vida según el nivel
     */
    private int calcularVidaSegunNivel(int vidaBase, int nivel) {
        return vidaBase + ((nivel - 1) * 10);
    }

    /**
     * Calcula el ataque según el nivel
     */
    private int calcularAtaqueSegunNivel(int ataqueBase, int nivel) {
        return ataqueBase + ((nivel - 1) * 3);
    }

    /**
     * Calcula la defensa según el nivel
     */
    private int calcularDefensaSegunNivel(int defensaBase, int nivel) {
        return defensaBase + ((nivel - 1) * 2);
    }

    /**
     * Calcula la experiencia otorgada según el nivel
     */
    private int calcularExperienciaSegunNivel(int expBase, int nivel) {
        return expBase + ((nivel - 1) * 5);
    }

    /**
     * Genera un nombre aleatorio para la criatura
     */
    private static String generarNombreAleatorio(TipoCriatura tipo) {
        String[] prefijos = {"Oscuro", "Salvaje", "Feroz", "Corrupto", "Antiguo", "Maldito"};
        String prefijo = prefijos[(int)(Math.random() * prefijos.length)];
        return prefijo + " " + tipo.name().replace("_", " ");
    }

    /**
     * Genera un nivel aleatorio entre 1 y 5
     */
    private static int generarNivelAleatorio() {
        return 1 + (int)(Math.random() * 5);
    }

    /**
     * Muestra un mensaje narrativo cuando aparece la criatura
     */
    private void mostrarMensajeAparicion() {
        System.out.println("\n⚠️  ¡UNA CRIATURA SALVAJE APARECE!");
        System.out.println("💀 " + nombre + " [" + tipo.name() + " Nv." + nivel + "]");
        System.out.println("🔴 Amenaza: " + tipo.getNivelAmenaza());
        System.out.println();
    }


    // ============================================
    // GETTERS (ACCESO A INFORMACIÓN)
    // ============================================

    public String getNombre() {
        return nombre;
    }

    public TipoCriatura getTipo() {
        return tipo;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public int getNivel() {
        return nivel;
    }

    public boolean estaViva() {
        return estaViva;
    }

    public boolean esAgresiva() {
        return esAgresiva;
    }

    public int getExperienciaOtorgada() {
        return experienciaOtorgada;
    }

    public int getPosicionX() {
        return posicionX;
    }

    public int getPosicionY() {
        return posicionY;
    }


    // ============================================
    // SETTERS (MODIFICACIÓN CONTROLADA)
    // ============================================

    /**
     * Modifica el nombre de la criatura
     */
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        }
    }

    /**
     * Modifica la vida de forma controlada
     */
    public void setVida(int vida) {
        if (vida < 0) {
            this.vida = 0;
            this.estaViva = false;
        } else if (vida > this.vidaMaxima) {
            this.vida = this.vidaMaxima;
        } else {
            this.vida = vida;
        }
    }

    /**
     * Modifica el estado de agresividad
     */
    public void setAgresiva(boolean agresiva) {
        this.esAgresiva = agresiva;
    }

    /**
     * Modifica la posición de la criatura
     */
    public void setPosicion(int x, int y) {
        this.posicionX = x;
        this.posicionY = y;
    }


    // ============================================
    // COMPORTAMIENTOS PRINCIPALES
    // ============================================

    /**
     * COMPORTAMIENTO 1: Mostrar estado de la criatura
     * Descripción narrativa: La criatura se presenta ante el héroe,
     * mostrando su poder y disposición para el combate.
     */
    public void mostrarEstado() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║           INFORMACIÓN DE LA CRIATURA               ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        // Información básica
        System.out.println("\n💀 IDENTIDAD:");
        System.out.println("   Nombre: " + nombre);
        System.out.println("   Tipo:   " + tipo.name().replace("_", " "));
        System.out.println("   Nivel:  " + nivel);
        System.out.println("   Estado: " + (estaViva ? "🟢 Viva" : "💀 Derrotada"));

        // Estadísticas
        System.out.println("\n⚔️  ESTADÍSTICAS:");
        System.out.println("   Vida:    " + vida + "/" + vidaMaxima + " HP " +
                obtenerBarraVida());
        System.out.println("   Ataque:  " + ataque);
        System.out.println("   Defensa: " + defensa);

        // Amenaza y recompensa
        System.out.println("\n⚠️  INFORMACIÓN:");
        System.out.println("   Amenaza:    " + tipo.obtenerEmojiAmenaza() + " " + tipo.getNivelAmenaza());
        System.out.println("   Recompensa: " + experienciaOtorgada + " EXP");
        System.out.println("   Agresiva:   " + (esAgresiva ? "Sí" : "No"));

        // Posición
        System.out.println("\n🗺️  UBICACIÓN:");
        System.out.println("   Posición: (" + posicionX + ", " + posicionY + ")");

        System.out.println("\n════════════════════════════════════════════════════\n");
    }

    /**
     * Método auxiliar para crear barra de vida visual
     */
    private String obtenerBarraVida() {
        if (!estaViva) {
            return "[💀💀💀💀💀💀💀💀💀💀] 0%";
        }

        int porcentaje = (int)((vida * 100.0) / vidaMaxima);
        int barras = porcentaje / 10;

        StringBuilder barra = new StringBuilder("[");
        for (int i = 0; i < 10; i++) {
            if (i < barras) {
                barra.append("█");
            } else {
                barra.append("░");
            }
        }
        barra.append("] " + porcentaje + "%");
        return barra.toString();
    }


    /**
     * COMPORTAMIENTO 2: Atacar a un personaje
     * Descripción narrativa: La criatura lanza un ataque feroz contra el héroe,
     * utilizando sus habilidades naturales y su instinto depredador.
     *
     * @param objetivo PersonajeJugador que será atacado
     * @return Mensaje describiendo el ataque
     */
    public String atacar(PersonajeJugador objetivo) {
        if (!this.estaViva) {
            return "💀 " + nombre + " está derrotada y no puede atacar.";
        }

        if (objetivo == null || !objetivo.estaVivo()) {
            return "❌ " + nombre + " no encuentra un objetivo válido.";
        }

        // Calcular daño con variación aleatoria (±20%)
        int danoBase = this.ataque;
        int variacion = (int)(danoBase * 0.2);
        int danoFinal = danoBase - variacion + (int)(Math.random() * (variacion * 2));

        // Mensaje de ataque según el tipo
        String mensajeAtaque = obtenerMensajeAtaqueSegunTipo();

        // Aplicar daño al objetivo
        String resultadoDano = objetivo.recibirDano(danoFinal);

        String mensaje = mensajeAtaque + "\n";
        mensaje += "   💥 Daño infligido: " + danoFinal + " puntos\n";
        mensaje += resultadoDano;

        return mensaje;
    }

    /**
     * Obtiene un mensaje de ataque personalizado según el tipo de criatura
     */
    private String obtenerMensajeAtaqueSegunTipo() {
        switch (tipo) {
            case GOBLIN:
                return "🗡️  " + nombre + " ataca con su tosca daga!";
            case LOBO_SALVAJE:
                return "🐺 " + nombre + " lanza una mordida feroz!";
            case ESQUELETO_GUERRERO:
                return "💀 " + nombre + " blande su espada oxidada!";
            case ORCO_BERSERKER:
                return "⚔️  " + nombre + " golpea con furia brutal!";
            case DRAGON_JOVEN:
                return "🐉 " + nombre + " exhala una llamarada ardiente!";
            case DEMONIO_MENOR:
                return "👹 " + nombre + " lanza energía oscura corrupta!";
            default:
                return "⚔️  " + nombre + " ataca!";
        }
    }


    /**
     * COMPORTAMIENTO 3: Recibir daño
     * Descripción narrativa: La criatura es golpeada por el héroe,
     * sus defensas naturales absorben parte del daño pero aún sufre heridas.
     *
     * @param dano Cantidad de daño recibido
     * @return Mensaje describiendo el daño recibido
     */
    public String recibirDano(int dano) {
        if (!this.estaViva) {
            return "💀 " + nombre + " ya está derrotada.";
        }

        // La defensa reduce el daño
        int danoReducido = dano - (this.defensa / 2);
        if (danoReducido < 1) {
            danoReducido = 1;  // Siempre recibe al menos 1 de daño
        }

        int vidaAnterior = this.vida;
        this.vida = Math.max(0, this.vida - danoReducido);
        int vidaPerdida = vidaAnterior - this.vida;

        String mensaje = "💥 " + nombre + " recibe el impacto!\n";
        mensaje += "   🛡️  Defensa: " + dano + " → " + danoReducido + " (-" + (dano - danoReducido) + " bloqueado)\n";
        mensaje += "   ❤️  Vida: " + vidaAnterior + " → " + this.vida + " (-" + vidaPerdida + " HP)";

        // Verificar si murió
        if (this.vida == 0) {
            this.estaViva = false;
            mensaje += "\n\n💀 ¡" + nombre + " ha sido derrotada!";
            mensaje += "\n🎉 Recompensa: " + experienciaOtorgada + " puntos de experiencia";
        } else if (this.vida < this.vidaMaxima * 0.3) {
            mensaje += "\n   ⚠️  " + nombre + " está gravemente herida!";
        }

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 4: Moverse por el mapa
     * Descripción narrativa: La criatura se desplaza por su territorio,
     * patrullando o persiguiendo a sus presas.
     *
     * @param direccion Dirección del movimiento
     * @param pasos Cantidad de pasos
     * @return Mensaje describiendo el movimiento
     */
    public String mover(String direccion, int pasos) {
        if (!this.estaViva) {
            return "💀 " + nombre + " no puede moverse (está derrotada).";
        }

        int xAnterior = this.posicionX;
        int yAnterior = this.posicionY;

        direccion = direccion.toLowerCase();
        switch (direccion) {
            case "norte":
            case "arriba":
                posicionY += pasos;
                break;
            case "sur":
            case "abajo":
                posicionY -= pasos;
                break;
            case "este":
            case "derecha":
                posicionX += pasos;
                break;
            case "oeste":
            case "izquierda":
                posicionX -= pasos;
                break;
            default:
                return "❌ Dirección no válida";
        }

        String mensaje = "🚶 " + nombre + " se mueve " + pasos + " pasos hacia el " + direccion + ".\n";
        mensaje += "   📍 Posición: (" + xAnterior + ", " + yAnterior + ") → (" + posicionX + ", " + posicionY + ")";

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 5: Regenerar vida
     * Descripción narrativa: La criatura se recupera naturalmente,
     * sanando sus heridas con el tiempo.
     *
     * @param cantidad Cantidad de vida a regenerar
     * @return Mensaje describiendo la regeneración
     */
    public String regenerar(int cantidad) {
        if (!this.estaViva) {
            return "💀 " + nombre + " no puede regenerarse (está derrotada).";
        }

        int vidaAnterior = this.vida;
        this.vida = Math.min(this.vida + cantidad, this.vidaMaxima);
        int vidaRecuperada = this.vida - vidaAnterior;

        if (vidaRecuperada == 0) {
            return "✅ " + nombre + " ya tiene vida completa.";
        }

        String mensaje = "💚 " + nombre + " regenera " + vidaRecuperada + " puntos de vida.\n";
        mensaje += "   ❤️  Vida: " + vidaAnterior + " → " + this.vida + "/" + vidaMaxima;

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 6: Volverse pacífica temporalmente
     * Descripción narrativa: La criatura retrocede asustada o se calma momentáneamente.
     */
    public String volversePacifica() {
        if (!this.estaViva) {
            return "💀 " + nombre + " está derrotada.";
        }

        this.esAgresiva = false;
        return "🕊️  " + nombre + " retrocede y se vuelve menos agresiva...";
    }


    /**
     * COMPORTAMIENTO 7: Enfurecerse
     * Descripción narrativa: La criatura entra en frenesí aumentando su poder.
     */
    public String enfurecerse() {
        if (!this.estaViva) {
            return "💀 " + nombre + " está derrotada.";
        }

        this.esAgresiva = true;
        int ataqueAnterior = this.ataque;
        this.ataque = (int)(this.ataque * 1.2);  // +20% ataque

        String mensaje = "😡 ¡" + nombre + " entra en FRENESÍ!\n";
        mensaje += "   ⚔️  Ataque aumentado: " + ataqueAnterior + " → " + this.ataque + " (+20%)";

        return mensaje;
    }


    /**
     * Calcula la distancia a un objetivo
     *
     * @param objetivo PersonajeJugador objetivo
     * @return Distancia euclidiana
     */
    public double calcularDistanciaA(PersonajeJugador objetivo) {
        int deltaX = this.posicionX - objetivo.getPosicionX();
        int deltaY = this.posicionY - objetivo.getPosicionY();
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }


    /**
     * Obtiene un resumen breve de la criatura
     */
    @Override
    public String toString() {
        return nombre + " [" + tipo.name() + " Nv." + nivel + "] " +
                "HP:" + vida + "/" + vidaMaxima +
                (estaViva ? " 🟢" : " 💀");
    }
}