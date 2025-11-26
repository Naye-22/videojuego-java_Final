import java.util.Scanner;

/**
 * CLASE PRINCIPAL: JuegoMain
 * Archivo: JuegoMain.java
 *
 * Clase principal ejecutable de "Legends of Aether"
 * Integra y demuestra todas las clases y relaciones del sistema
 *
 * INTEGRACIÓN COMPLETA:
 * - PersonajeJugador (usa TipoPersonaje)
 * - CriaturaEnemiga (usa TipoCriatura)
 * - ObjetoRecolectable (usa RarezaObjeto)
 * - Nivel (contiene enemigos y objetos)
 * - Todas las relaciones entre clases
 */

public class JuegoMain {

    // Scanner para entrada del usuario
    private static Scanner scanner = new Scanner(System.in);

    // Variables del juego
    private static PersonajeJugador jugador;
    private static Nivel nivelActual;


    // ============================================
    // MÉTODO PRINCIPAL
    // ============================================

    /**
     * Punto de entrada del programa
     */
    public static void main(String[] args) {
        mostrarBanner();

        // Fase 1: Creación del personaje
        jugador = crearPersonaje();

        esperarEnter();

        // Fase 2: Demostración del sistema
        demostrarSistemaCompleto();

        esperarEnter();

        // Fase 3: Aventura interactiva (simulada)
        iniciarAventura();

        // Despedida
        mostrarDespedida();

        scanner.close();
    }


    // ============================================
    // FASE 1: CREACIÓN DEL PERSONAJE
    // ============================================

    /**
     * Crea el personaje del jugador
     */
    private static PersonajeJugador crearPersonaje() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║          CREACIÓN DEL PERSONAJE                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        // Mostrar tipos disponibles
        TipoPersonaje.mostrarResumenRapido();

        // Solicitar nombre
        System.out.print("Ingresa el nombre de tu héroe: ");
        String nombre = scanner.nextLine();

        // Solicitar tipo
        System.out.println("\nElige tu clase:");
        System.out.println("1. GUERRERO");
        System.out.println("2. MAGO");
        System.out.println("3. ARQUERO");
        System.out.println("4. ASESINO");
        System.out.print("\nOpción (1-4): ");

        int opcion = leerOpcion(1, 4);

        TipoPersonaje tipo = null;
        switch (opcion) {
            case 1: tipo = TipoPersonaje.GUERRERO; break;
            case 2: tipo = TipoPersonaje.MAGO; break;
            case 3: tipo = TipoPersonaje.ARQUERO; break;
            case 4: tipo = TipoPersonaje.ASESINO; break;
        }

        // Crear personaje
        PersonajeJugador personaje = new PersonajeJugador(nombre, tipo);

        // Mostrar información detallada del tipo elegido
        System.out.println("\n════════════════════════════════════════════════════");
        tipo.mostrarInformacion();

        // Mostrar estado inicial
        personaje.mostrarEstado();

        return personaje;
    }


    // ============================================
    // FASE 2: DEMOSTRACIÓN DEL SISTEMA
    // ============================================

    /**
     * Demuestra todas las funcionalidades del sistema
     */
    private static void demostrarSistemaCompleto() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║        DEMOSTRACIÓN DEL SISTEMA COMPLETO           ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        // 1. Demostrar enumeraciones
        demostrarEnumeraciones();
        esperarEnter();

        // 2. Demostrar criaturas
        demostrarCriaturas();
        esperarEnter();

        // 3. Demostrar objetos
        demostrarObjetos();
        esperarEnter();

        // 4. Demostrar niveles
        demostrarNiveles();
    }

    /**
     * Demuestra las enumeraciones
     */
    private static void demostrarEnumeraciones() {
        System.out.println("\n========== 1. ENUMERACIONES ==========\n");

        System.out.println("📋 TipoPersonaje:");
        TipoPersonaje.mostrarResumenRapido();

        System.out.println("📋 TipoCriatura:");
        TipoCriatura.mostrarResumenRapido();

        System.out.println("📋 RarezaObjeto:");
        RarezaObjeto.mostrarResumenRapido();
    }

    /**
     * Demuestra el sistema de criaturas
     */
    private static void demostrarCriaturas() {
        System.out.println("\n========== 2. SISTEMA DE CRIATURAS ==========\n");

        // Crear diferentes criaturas
        CriaturaEnemiga goblin = new CriaturaEnemiga("Goblin Salvaje", TipoCriatura.GOBLIN, 1);
        CriaturaEnemiga orco = new CriaturaEnemiga("Orco Brutal", TipoCriatura.ORCO_BERSERKER, 3);

        goblin.mostrarEstado();
        orco.mostrarEstado();
    }

    /**
     * Demuestra el sistema de objetos
     */
    private static void demostrarObjetos() {
        System.out.println("\n========== 3. SISTEMA DE OBJETOS ==========\n");

        // Generar objetos aleatorios
        System.out.println("Generando 5 objetos aleatorios...\n");

        for (int i = 0; i < 5; i++) {
            ObjetoRecolectable objeto = ObjetoRecolectable.generarObjetoAleatorio();
            System.out.println((i + 1) + ". " + objeto.toString());
        }

        System.out.println("\n");

        // Crear y mostrar un objeto específico
        ObjetoRecolectable pocionLegendaria = new ObjetoRecolectable(
                "Poción de Vida Suprema",
                "Restaura completamente la vida del héroe.",
                RarezaObjeto.LEGENDARIO,
                ObjetoRecolectable.TipoObjeto.POCION_VIDA,
                100
        );

        pocionLegendaria.mostrarInformacion();
    }

    /**
     * Demuestra el sistema de niveles
     */
    private static void demostrarNiveles() {
        System.out.println("\n========== 4. SISTEMA DE NIVELES ==========\n");

        // Crear un nivel de ejemplo
        Nivel nivel = new Nivel(
                "Bosque Encantado",
                "Un bosque místico lleno de criaturas mágicas y tesoros escondidos.",
                1,
                Nivel.DificultadNivel.NORMAL
        );

        // Poblar con enemigos y objetos
        System.out.println(nivel.poblarConEnemigos(3));
        System.out.println(nivel.poblarConObjetos(2));

        System.out.println();
        nivel.mostrarInformacion();
    }


    // ============================================
    // FASE 3: AVENTURA INTERACTIVA
    // ============================================

    /**
     * Inicia la aventura principal
     */
    private static void iniciarAventura() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║           ¡LA AVENTURA COMIENZA!                   ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        // Crear el primer nivel
        nivelActual = new Nivel(
                "Mazmorra Abandonada",
                "Una oscura mazmorra llena de peligros. Los antiguos moradores dejaron " +
                        "tesoros valiosos, pero criaturas hostiles han reclamado este lugar.",
                1,
                Nivel.DificultadNivel.FACIL
        );

        // Poblar nivel
        nivelActual.poblarConEnemigos(3);
        nivelActual.poblarConObjetos(2);

        // Entrar al nivel
        System.out.println(nivelActual.iniciar(jugador));

        esperarEnter();

        // Explorar el nivel
        explorarNivel();
    }

    /**
     * Explora el nivel actual
     */
    private static void explorarNivel() {
        boolean salir = false;

        while (!salir && jugador.estaVivo()) {
            System.out.println("\n╔════════════════════════════════════════════════════╗");
            System.out.println("║               MENÚ DE EXPLORACIÓN                  ║");
            System.out.println("╚════════════════════════════════════════════════════╝");

            System.out.println("\n¿Qué deseas hacer?");
            System.out.println("1. Ver mi estado");
            System.out.println("2. Ver enemigos en el nivel");
            System.out.println("3. Ver objetos disponibles");
            System.out.println("4. Combatir con un enemigo");
            System.out.println("5. Recolectar un objeto");
            System.out.println("6. Descansar");
            System.out.println("7. Completar nivel");
            System.out.println("8. Continuar aventura (siguiente nivel)");
            System.out.println("9. Salir del juego");

            System.out.print("\nOpción (1-9): ");
            int opcion = leerOpcion(1, 9);

            switch (opcion) {
                case 1:
                    jugador.mostrarEstado();
                    break;

                case 2:
                    System.out.println(nivelActual.listarEnemigosVivos());
                    break;

                case 3:
                    System.out.println(nivelActual.listarObjetosDisponibles());
                    break;

                case 4:
                    combatirEnemigo();
                    break;

                case 5:
                    recolectarObjeto();
                    break;

                case 6:
                    System.out.println("\n" + jugador.descansar());
                    break;

                case 7:
                    System.out.println(nivelActual.completar(jugador));
                    break;

                case 8:
                    avanzarSiguienteNivel();
                    break;

                case 9:
                    salir = true;
                    break;
            }

            if (!salir && opcion != 9) {
                esperarEnter();
            }
        }

        if (!jugador.estaVivo()) {
            System.out.println("\n💀 Has caído en combate...");
            System.out.println("   GAME OVER");
        }
    }

    /**
     * Sistema de combate
     */
    private static void combatirEnemigo() {
        // Obtener enemigos vivos
        java.util.List<CriaturaEnemiga> enemigosVivos = new java.util.ArrayList<>();
        for (CriaturaEnemiga enemigo : nivelActual.getEnemigos()) {
            if (enemigo.estaViva()) {
                enemigosVivos.add(enemigo);
            }
        }

        if (enemigosVivos.isEmpty()) {
            System.out.println("\n✅ No hay enemigos vivos en este nivel.");
            return;
        }

        // Mostrar enemigos
        System.out.println("\n💀 ENEMIGOS DISPONIBLES:");
        for (int i = 0; i < enemigosVivos.size(); i++) {
            System.out.println((i + 1) + ". " + enemigosVivos.get(i).toString());
        }

        System.out.print("\n¿A quién deseas atacar? (1-" + enemigosVivos.size() + "): ");
        int eleccion = leerOpcion(1, enemigosVivos.size());

        CriaturaEnemiga enemigo = enemigosVivos.get(eleccion - 1);

        // Combate por turnos
        System.out.println("\n⚔️  ¡COMBATE INICIADO!\n");

        while (jugador.estaVivo() && enemigo.estaViva()) {
            // Turno del jugador
            System.out.println("─".repeat(50));
            System.out.println("TURNO DEL JUGADOR:");
            System.out.println(jugador.atacar());
            System.out.println(enemigo.recibirDano(jugador.getAtaque()));

            if (!enemigo.estaViva()) {
                System.out.println("\n🎉 ¡Victoria! Has derrotado a " + enemigo.getNombre() + "!");
                System.out.println(jugador.ganarExperiencia(enemigo.getExperienciaOtorgada()));
                nivelActual.notificarMuerteEnemigo(enemigo);
                break;
            }

            System.out.println("\n[Presiona Enter para el turno del enemigo...]");
            scanner.nextLine();

            // Turno del enemigo
            System.out.println("─".repeat(50));
            System.out.println("TURNO DEL ENEMIGO:");
            System.out.println(enemigo.atacar(jugador));

            if (!jugador.estaVivo()) {
                System.out.println("\n💀 Has sido derrotado...");
                break;
            }

            System.out.println("\n[Presiona Enter para continuar...]");
            scanner.nextLine();
        }
    }

    /**
     * Sistema de recolección
     */
    private static void recolectarObjeto() {
        java.util.List<ObjetoRecolectable> objetos = nivelActual.getObjetos();

        if (objetos.isEmpty()) {
            System.out.println("\n📦 No hay objetos disponibles en este nivel.");
            return;
        }

        // Mostrar objetos
        System.out.println("\n✨ OBJETOS DISPONIBLES:");
        for (int i = 0; i < objetos.size(); i++) {
            System.out.println((i + 1) + ". " + objetos.get(i).toString());
        }

        System.out.print("\n¿Qué objeto deseas recolectar? (1-" + objetos.size() + "): ");
        int eleccion = leerOpcion(1, objetos.size());

        ObjetoRecolectable objeto = objetos.get(eleccion - 1);

        // Recolectar
        System.out.println("\n" + jugador.recolectar(objeto.getNombre()));
        nivelActual.notificarRecoleccion();

        // Preguntar si desea usar inmediatamente
        System.out.print("\n¿Deseas usar este objeto ahora? (s/n): ");
        String respuesta = scanner.nextLine().toLowerCase();

        if (respuesta.equals("s")) {
            System.out.println("\n" + objeto.usar(jugador));
        }
    }

    /**
     * Avanza al siguiente nivel
     */
    private static void avanzarSiguienteNivel() {
        if (!nivelActual.fueCompletado()) {
            System.out.println("\n⚠️  Debes completar el nivel actual primero!");
            return;
        }

        System.out.println("\n🗺️  Avanzando al siguiente nivel...\n");

        // Crear nuevo nivel más difícil
        int nuevoNumero = nivelActual.getNumeroNivel() + 1;

        String[] nombres = {
                "Cueva de Cristal",
                "Torre del Mago Oscuro",
                "Cementerio Maldito",
                "Castillo en Ruinas",
                "Santuario Antiguo"
        };

        String nombreNivel = nombres[(nuevoNumero - 1) % nombres.length];

        Nivel.DificultadNivel dificultad;
        if (nuevoNumero <= 2) {
            dificultad = Nivel.DificultadNivel.FACIL;
        } else if (nuevoNumero <= 4) {
            dificultad = Nivel.DificultadNivel.NORMAL;
        } else {
            dificultad = Nivel.DificultadNivel.DIFICIL;
        }

        nivelActual = new Nivel(
                nombreNivel,
                "Una zona peligrosa llena de enemigos y tesoros.",  // ← Agregar descripción
                nuevoNumero,
                dificultad
        );
        nivelActual.poblarConEnemigos(nuevoNumero + 2);
        nivelActual.poblarConObjetos(nuevoNumero);

        System.out.println(nivelActual.iniciar(jugador));
    }


    // ============================================
    // MÉTODOS AUXILIARES
    // ============================================

    /**
     * Muestra el banner del juego
     */
    private static void mostrarBanner() {
        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║                                                      ║");
        System.out.println("║          ⚔️  LEGENDS OF AETHER ⚔️                   ║");
        System.out.println("║                                                      ║");
        System.out.println("║         Un Videojuego de Aventura y Acción          ║");
        System.out.println("║                                                      ║");
        System.out.println("║              Proyecto de POO - 2024                  ║");
        System.out.println("║                                                      ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println("\n");
    }

    /**
     * Muestra mensaje de despedida
     */
    private static void mostrarDespedida() {
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║              GRACIAS POR JUGAR                       ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");

        System.out.println("\n📊 ESTADÍSTICAS FINALES:");
        System.out.println(jugador.toString());
        System.out.println("Nivel completado: " + nivelActual.getNombre());

        System.out.println("\n✅ CONCEPTOS POO APLICADOS:");
        System.out.println("   ✓ Encapsulamiento");
        System.out.println("   ✓ Abstracción");
        System.out.println("   ✓ Enumeraciones avanzadas");
        System.out.println("   ✓ Relaciones entre clases");
        System.out.println("   ✓ Agregación y Composición");

        System.out.println("\n¡Hasta la próxima aventura en Aether! 🌟\n");
    }

    /**
     * Lee una opción válida del usuario
     */
    private static int leerOpcion(int min, int max) {
        int opcion = -1;
        boolean valido = false;

        while (!valido) {
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                if (opcion >= min && opcion <= max) {
                    valido = true;
                } else {
                    System.out.print("Opción inválida. Intenta de nuevo (" + min + "-" + max + "): ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Debe ser un número. Intenta de nuevo (" + min + "-" + max + "): ");
            }
        }

        return opcion;
    }

    /**
     * Espera que el usuario presione Enter
     */
    private static void esperarEnter() {
        System.out.println("\n[Presiona Enter para continuar...]");
        scanner.nextLine();
    }
}