import java.util.ArrayList;
import java.util.List;

/**
 * CLASE: Nivel
 * Archivo: Nivel.java
 *
 * Representa una zona o nivel del juego "Legends of Aether"
 * Cada nivel contiene enemigos y objetos que el jugador puede encontrar
 *
 * CONCEPTOS POO APLICADOS:
 * - Encapsulamiento: Todos los atributos son privados
 * - Abstracción: Modela solo características esenciales de un nivel
 * - Agregación: El nivel CONTIENE enemigos y objetos
 * - Relación con múltiples clases: CriaturaEnemiga, ObjetoRecolectable, PersonajeJugador
 */

public class Nivel {

    // ============================================
    // ATRIBUTOS PRIVADOS (ENCAPSULAMIENTO)
    // ============================================

    // Atributos de identidad
    private String nombre;
    private String descripcion;
    private int numeroNivel;

    // Atributos de dificultad
    private DificultadNivel dificultad;
    private int nivelRecomendado;

    // AGREGACIÓN: El nivel CONTIENE listas de criaturas y objetos
    private List<CriaturaEnemiga> enemigos;
    private List<ObjetoRecolectable> objetos;

    // Atributos de estado
    private boolean fueCompletado;
    private int enemigosRestantes;
    private int objetosRecolectados;

    // Atributos de dimensiones
    private int ancho;
    private int alto;

    // Recompensa por completar
    private int experienciaRecompensa;


    // ============================================
    // ENUMERACIÓN INTERNA: DificultadNivel
    // ============================================

    /**
     * Niveles de dificultad del nivel/zona
     */
    public enum DificultadNivel {
        MUY_FACIL("Muy Fácil", "🟢", 1.0, "Perfecto para principiantes"),
        FACIL("Fácil", "🟡", 1.3, "Desafío ligero para aventureros novatos"),
        NORMAL("Normal", "🟠", 1.6, "Equilibrio entre desafío y diversión"),
        DIFICIL("Difícil", "🔴", 2.0, "Requiere estrategia y habilidad"),
        MUY_DIFICIL("Muy Difícil", "🟣", 2.5, "Solo para veteranos experimentados"),
        LEGENDARIO("Legendario", "⚫", 3.0, "El desafío definitivo de Aether");

        private final String nombre;
        private final String emoji;
        private final double multiplicadorDificultad;
        private final String descripcion;

        DificultadNivel(String nombre, String emoji, double multiplicador, String descripcion) {
            this.nombre = nombre;
            this.emoji = emoji;
            this.multiplicadorDificultad = multiplicador;
            this.descripcion = descripcion;
        }

        public String getNombre() { return nombre; }
        public String getEmoji() { return emoji; }
        public double getMultiplicadorDificultad() { return multiplicadorDificultad; }
        public String getDescripcion() { return descripcion; }
    }


    // ============================================
    // CONSTRUCTORES
    // ============================================

    /**
     * Constructor completo
     *
     * @param nombre Nombre del nivel
     * @param descripcion Descripción narrativa
     * @param numeroNivel Número secuencial del nivel
     * @param dificultad Dificultad del nivel
     */
    public Nivel(String nombre, String descripcion, int numeroNivel, DificultadNivel dificultad) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.numeroNivel = numeroNivel;
        this.dificultad = dificultad;

        // Calcular nivel recomendado según el número y dificultad
        this.nivelRecomendado = (int)(numeroNivel * dificultad.getMultiplicadorDificultad());

        // Inicializar listas vacías
        this.enemigos = new ArrayList<>();
        this.objetos = new ArrayList<>();

        // Estado inicial
        this.fueCompletado = false;
        this.enemigosRestantes = 0;
        this.objetosRecolectados = 0;

        // Dimensiones del nivel (100x100 por defecto)
        this.ancho = 100;
        this.alto = 100;

        // Recompensa base
        this.experienciaRecompensa = numeroNivel * 50;

        // Mensaje de creación
        mostrarMensajeCreacion();
    }

    /**
     * Constructor simplificado (dificultad NORMAL por defecto)
     *
     * @param nombre Nombre del nivel
     * @param numeroNivel Número del nivel
     */
    public Nivel(String nombre, int numeroNivel) {
        this(nombre,
                "Una zona peligrosa de Aether esperando ser explorada.",
                numeroNivel,
                DificultadNivel.NORMAL);
    }


    // ============================================
    // MÉTODOS PRIVADOS (LÓGICA INTERNA)
    // ============================================

    /**
     * Muestra un mensaje cuando se crea el nivel
     */
    private void mostrarMensajeCreacion() {
        System.out.println("\n🗺️  NUEVO NIVEL DESCUBIERTO: " + nombre);
        System.out.println("   " + dificultad.getEmoji() + " Dificultad: " + dificultad.getNombre());
        System.out.println("   📊 Nivel recomendado: " + nivelRecomendado);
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

    public int getNumeroNivel() {
        return numeroNivel;
    }

    public DificultadNivel getDificultad() {
        return dificultad;
    }

    public int getNivelRecomendado() {
        return nivelRecomendado;
    }

    public List<CriaturaEnemiga> getEnemigos() {
        // Retornar copia para mantener encapsulamiento
        return new ArrayList<>(enemigos);
    }

    public List<ObjetoRecolectable> getObjetos() {
        // Retornar copia para mantener encapsulamiento
        return new ArrayList<>(objetos);
    }

    public boolean fueCompletado() {
        return fueCompletado;
    }

    public int getEnemigosRestantes() {
        return enemigosRestantes;
    }

    public int getObjetosRecolectados() {
        return objetosRecolectados;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public int getExperienciaRecompensa() {
        return experienciaRecompensa;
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

    public void setDimensiones(int ancho, int alto) {
        if (ancho > 0 && alto > 0) {
            this.ancho = ancho;
            this.alto = alto;
        }
    }


    // ============================================
    // COMPORTAMIENTOS PRINCIPALES
    // ============================================

    /**
     * COMPORTAMIENTO 1: Mostrar información del nivel
     * Descripción narrativa: El aventurero estudia el mapa y evalúa
     * los peligros y tesoros que le esperan en esta zona de Aether.
     */
    public void mostrarInformacion() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║             INFORMACIÓN DEL NIVEL                  ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        // Información básica
        System.out.println("\n🗺️  ZONA: " + nombre);
        System.out.println("📍 Nivel #" + numeroNivel);
        System.out.println("─".repeat(50));

        // Descripción
        System.out.println("\n📜 DESCRIPCIÓN:");
        System.out.println("   " + descripcion);

        // Dificultad
        System.out.println("\n⚠️  DIFICULTAD:");
        System.out.println("   " + dificultad.getEmoji() + " " + dificultad.getNombre() +
                " (x" + dificultad.getMultiplicadorDificultad() + ")");
        System.out.println("   Nivel recomendado: " + nivelRecomendado);
        System.out.println("   " + dificultad.getDescripcion());

        // Estadísticas
        System.out.println("\n📊 ESTADÍSTICAS:");
        System.out.println("   Dimensiones:      " + ancho + "x" + alto);
        System.out.println("   Enemigos:         " + enemigos.size() + " total, " +
                enemigosRestantes + " vivos");
        System.out.println("   Objetos:          " + objetos.size() + " total, " +
                (objetos.size() - objetosRecolectados) + " disponibles");
        System.out.println("   Estado:           " + (fueCompletado ? "✅ Completado" : "⏳ En progreso"));

        // Recompensa
        System.out.println("\n🎁 RECOMPENSA:");
        System.out.println("   Experiencia:      " + experienciaRecompensa + " EXP");

        System.out.println("\n════════════════════════════════════════════════════\n");
    }


    /**
     * COMPORTAMIENTO 2: Agregar enemigo al nivel
     * Descripción narrativa: Una criatura hostil aparece en esta zona,
     * aumentando el peligro para los aventureros.
     *
     * @param enemigo Criatura a agregar
     * @return Mensaje de confirmación
     */
    public String agregarEnemigo(CriaturaEnemiga enemigo) {
        if (enemigo == null) {
            return "❌ No se puede agregar un enemigo nulo.";
        }

        enemigos.add(enemigo);
        if (enemigo.estaViva()) {
            enemigosRestantes++;
        }

        // Posicionar enemigo aleatoriamente en el nivel
        int x = (int)(Math.random() * ancho);
        int y = (int)(Math.random() * alto);
        enemigo.setPosicion(x, y);

        return "💀 " + enemigo.getNombre() + " ha aparecido en " + nombre + "!\n" +
                "   📍 Posición: (" + x + ", " + y + ")";
    }


    /**
     * COMPORTAMIENTO 3: Agregar objeto al nivel
     * Descripción narrativa: Un objeto valioso se encuentra disperso
     * en esta zona, esperando ser descubierto por aventureros astutos.
     *
     * @param objeto Objeto a agregar
     * @return Mensaje de confirmación
     */
    public String agregarObjeto(ObjetoRecolectable objeto) {
        if (objeto == null) {
            return "❌ No se puede agregar un objeto nulo.";
        }

        objetos.add(objeto);

        return "✨ " + objeto.getNombre() + " " + objeto.getRareza().getEmoji() +
                " ha sido colocado en " + nombre + "!";
    }


    /**
     * COMPORTAMIENTO 4: Poblar nivel con enemigos aleatorios
     * Descripción narrativa: El nivel se llena de criaturas hostiles
     * apropiadas para su dificultad y temática.
     *
     * @param cantidad Cantidad de enemigos a generar
     * @return Mensaje describiendo la población
     */
    public String poblarConEnemigos(int cantidad) {
        if (cantidad <= 0) {
            return "❌ La cantidad debe ser positiva.";
        }

        int generados = 0;

        for (int i = 0; i < cantidad; i++) {
            // Generar criatura apropiada para el nivel
            TipoCriatura tipo = TipoCriatura.obtenerCriaturaSegunNivel(nivelRecomendado);

            // Nivel del enemigo basado en el nivel recomendado (±1)
            int nivelEnemigo = Math.max(1, nivelRecomendado + ((int)(Math.random() * 3) - 1));

            CriaturaEnemiga enemigo = new CriaturaEnemiga(tipo);
            agregarEnemigo(enemigo);
            generados++;
        }

        return "💀 " + nombre + " ha sido poblado con " + generados + " criaturas hostiles!\n" +
                "   ⚠️  Los aventureros deben estar preparados...";
    }


    /**
     * COMPORTAMIENTO 5: Poblar nivel con objetos aleatorios
     * Descripción narrativa: Objetos valiosos son dispersados por el nivel,
     * recompensando la exploración minuciosa.
     *
     * @param cantidad Cantidad de objetos a generar
     * @return Mensaje describiendo la población
     */
    public String poblarConObjetos(int cantidad) {
        if (cantidad <= 0) {
            return "❌ La cantidad debe ser positiva.";
        }

        int generados = 0;

        for (int i = 0; i < cantidad; i++) {
            ObjetoRecolectable objeto = ObjetoRecolectable.generarObjetoAleatorio();
            agregarObjeto(objeto);
            generados++;
        }

        return "✨ " + nombre + " contiene " + generados + " objetos esperando ser descubiertos!\n" +
                "   🔍 La exploración será recompensada...";
    }


    /**
     * COMPORTAMIENTO 6: Iniciar nivel (entrar al nivel)
     * Descripción narrativa: El héroe cruza el umbral hacia una nueva zona,
     * preparándose mentalmente para los desafíos que le esperan.
     *
     * @param jugador Personaje que entra al nivel
     * @return Mensaje narrativo de entrada
     */
    public String iniciar(PersonajeJugador jugador) {
        if (jugador == null || !jugador.estaVivo()) {
            return "❌ El jugador no está disponible para entrar al nivel.";
        }

        String mensaje = "\n╔════════════════════════════════════════════════════╗\n";
        mensaje += "║           ENTRANDO A NUEVA ZONA                    ║\n";
        mensaje += "╚════════════════════════════════════════════════════╝\n\n";

        mensaje += "🗺️  " + jugador.getNombre() + " entra a: " + nombre + "\n";
        mensaje += "   " + dificultad.getEmoji() + " Dificultad: " + dificultad.getNombre() + "\n";
        mensaje += "   📊 Tu nivel: " + jugador.getNivel() + " | Recomendado: " + nivelRecomendado + "\n\n";

        // Advertencia si está bajo de nivel
        if (jugador.getNivel() < nivelRecomendado) {
            mensaje += "   ⚠️  ADVERTENCIA: Este nivel puede ser muy difícil para ti!\n\n";
        } else if (jugador.getNivel() > nivelRecomendado + 3) {
            mensaje += "   ℹ️  Este nivel debería ser fácil para tu nivel actual.\n\n";
        }

        mensaje += "📜 " + descripcion + "\n\n";
        mensaje += "💀 Enemigos detectados: " + enemigosRestantes + "\n";
        mensaje += "✨ Objetos estimados: " + (objetos.size() - objetosRecolectados) + "\n";
        mensaje += "🎁 Recompensa: " + experienciaRecompensa + " EXP\n";

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 7: Completar nivel
     * Descripción narrativa: El héroe ha limpiado la zona de amenazas
     * y puede reclamar su recompensa con orgullo.
     *
     * @param jugador Personaje que completa el nivel
     * @return Mensaje de completación
     */
    public String completar(PersonajeJugador jugador) {
        if (fueCompletado) {
            return "✅ Este nivel ya fue completado anteriormente.";
        }

        if (enemigosRestantes > 0) {
            return "❌ Aún quedan " + enemigosRestantes + " enemigos vivos.\n" +
                    "   ¡Debes derrotar a todos para completar el nivel!";
        }

        fueCompletado = true;

        String mensaje = "\n╔════════════════════════════════════════════════════╗\n";
        mensaje += "║            🎉 NIVEL COMPLETADO 🎉                  ║\n";
        mensaje += "╚════════════════════════════════════════════════════╝\n\n";

        mensaje += "✅ " + jugador.getNombre() + " ha conquistado: " + nombre + "!\n\n";

        mensaje += "📊 ESTADÍSTICAS:\n";
        mensaje += "   💀 Enemigos derrotados: " + enemigos.size() + "\n";
        mensaje += "   ✨ Objetos recolectados: " + objetosRecolectados + "/" + objetos.size() + "\n\n";

        // Otorgar recompensa
        if (jugador != null && jugador.estaVivo()) {
            mensaje += jugador.ganarExperiencia(experienciaRecompensa);
        }

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 8: Notificar muerte de enemigo
     * Actualiza el contador cuando un enemigo muere
     *
     * @param enemigo Enemigo que murió
     */
    public void notificarMuerteEnemigo(CriaturaEnemiga enemigo) {
        if (enemigo != null && !enemigo.estaViva() && enemigosRestantes > 0) {
            enemigosRestantes--;

            if (enemigosRestantes == 0) {
                System.out.println("\n🎊 ¡Todos los enemigos de " + nombre + " han sido derrotados!");
                System.out.println("   Puedes completar el nivel ahora.\n");
            }
        }
    }


    /**
     * COMPORTAMIENTO 9: Notificar recolección de objeto
     * Actualiza el contador cuando se recoge un objeto
     */
    public void notificarRecoleccion() {
        if (objetosRecolectados < objetos.size()) {
            objetosRecolectados++;
        }
    }


    /**
     * COMPORTAMIENTO 10: Listar enemigos vivos
     * Descripción narrativa: El héroe examina el área, identificando
     * las amenazas que aún acechan en las sombras.
     *
     * @return Lista de enemigos vivos
     */
    public String listarEnemigosVivos() {
        List<CriaturaEnemiga> vivos = new ArrayList<>();

        for (CriaturaEnemiga enemigo : enemigos) {
            if (enemigo.estaViva()) {
                vivos.add(enemigo);
            }
        }

        if (vivos.isEmpty()) {
            return "✅ No hay enemigos vivos en " + nombre + ".";
        }

        StringBuilder mensaje = new StringBuilder("\n💀 ENEMIGOS EN " + nombre.toUpperCase() + ":\n");
        mensaje.append("─".repeat(50)).append("\n");

        for (int i = 0; i < vivos.size(); i++) {
            CriaturaEnemiga enemigo = vivos.get(i);
            mensaje.append((i + 1)).append(". ").append(enemigo.toString()).append("\n");
            mensaje.append("   📍 Posición: (").append(enemigo.getPosicionX())
                    .append(", ").append(enemigo.getPosicionY()).append(")\n");
        }

        return mensaje.toString();
    }


    /**
     * COMPORTAMIENTO 11: Listar objetos disponibles
     * Descripción narrativa: El héroe busca tesoros escondidos
     * en cada rincón de la zona.
     *
     * @return Lista de objetos no recolectados
     */
    public String listarObjetosDisponibles() {
        if (objetos.isEmpty()) {
            return "📦 No hay objetos en " + nombre + ".";
        }

        StringBuilder mensaje = new StringBuilder("\n✨ OBJETOS EN " + nombre.toUpperCase() + ":\n");
        mensaje.append("─".repeat(50)).append("\n");

        for (int i = 0; i < objetos.size(); i++) {
            ObjetoRecolectable objeto = objetos.get(i);
            mensaje.append((i + 1)).append(". ").append(objeto.toString()).append("\n");
        }

        mensaje.append("\n📊 Recolectados: ").append(objetosRecolectados)
                .append("/").append(objetos.size());

        return mensaje.toString();
    }


    /**
     * Obtiene el enemigo más cercano a una posición
     *
     * @param x Coordenada X
     * @param y Coordenada Y
     * @return Enemigo más cercano o null si no hay enemigos vivos
     */
    public CriaturaEnemiga obtenerEnemigoMasCercano(int x, int y) {
        CriaturaEnemiga masCercano = null;
        double distanciaMinima = Double.MAX_VALUE;

        for (CriaturaEnemiga enemigo : enemigos) {
            if (enemigo.estaViva()) {
                double distancia = calcularDistancia(x, y,
                        enemigo.getPosicionX(), enemigo.getPosicionY());

                if (distancia < distanciaMinima) {
                    distanciaMinima = distancia;
                    masCercano = enemigo;
                }
            }
        }

        return masCercano;
    }

    /**
     * Calcula distancia euclidiana entre dos puntos
     */
    private double calcularDistancia(int x1, int y1, int x2, int y2) {
        int dx = x2 - x1;
        int dy = y2 - y1;
        return Math.sqrt(dx * dx + dy * dy);
    }


    /**
     * Obtiene un resumen breve del nivel
     */
    @Override
    public String toString() {
        return nombre + " [Nv." + numeroNivel + "] " + dificultad.getEmoji() +
                " - " + enemigosRestantes + " enemigos, " +
                (objetos.size() - objetosRecolectados) + " objetos";
    }
}
