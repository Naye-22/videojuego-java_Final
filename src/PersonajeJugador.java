import java.util.ArrayList;
import java.util.List;

/**

 * Representa al personaje controlado por el jugador en "Legends of Aether"

 * CONCEPTOS POO APLICADOS:
 * - Encapsulamiento: Todos los atributos son privados
 * - Abstracción: Modela solo las características esenciales de un héroe
 * - Relación con TipoPersonaje (enum): Composición
 * - Relación con ObjetoRecolectable: Agregación (inventario)
 */

public class PersonajeJugador {

    // ============================================
    // ATRIBUTOS PRIVADOS (ENCAPSULAMIENTO)
    // ============================================

    // Atributos de identidad
    private String nombre;
    private TipoPersonaje tipo;  // RELACIÓN con la enumeración

    // Atributos de combate
    private int vida;
    private int vidaMaxima;
    private int energia;
    private int energiaMaxima;
    private int ataque;
    private int defensa;

    // Atributos de progresión
    private int nivel;
    private int experiencia;
    private int experienciaParaSiguienteNivel;

    // Atributos de posición
    private int posicionX;
    private int posicionY;

    // RELACIÓN: El personaje tiene una lista de objetos (Agregación)
    private List<String> inventario;  // Por ahora usamos String, luego será ObjetoRecolectable
    private int capacidadInventario;


    // ============================================
    // CONSTRUCTOR
    // ============================================

    /**
     * Constructor del personaje jugador
     * Inicializa el personaje con estadísticas basadas en su tipo
     *
     * @param nombre Nombre del personaje
     * @param tipo Tipo de personaje (GUERRERO, MAGO, ARQUERO, ASESINO)
     */
    public PersonajeJugador(String nombre, TipoPersonaje tipo) {
        // Validar que el nombre no esté vacío
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Héroe Anónimo";
        } else {
            this.nombre = nombre;
        }

        this.tipo = tipo;
        this.nivel = 1;
        this.experiencia = 0;
        this.experienciaParaSiguienteNivel = 100;

        // Inicializar posición en el origen
        this.posicionX = 0;
        this.posicionY = 0;

        // Inicializar estadísticas según el tipo usando el enum
        this.vidaMaxima = tipo.getVidaBase();
        this.vida = this.vidaMaxima;  // Inicia con vida completa

        this.energiaMaxima = tipo.getEnergiaBase();
        this.energia = this.energiaMaxima;  // Inicia con energía completa

        this.ataque = tipo.getAtaqueBase();
        this.defensa = tipo.getDefensaBase();

        // Inicializar inventario
        this.inventario = new ArrayList<>();
        this.capacidadInventario = 10;

        // Mensaje de bienvenida
        mostrarMensajeCreacion();
    }


    // ============================================
    // MÉTODO PRIVADO (LÓGICA INTERNA)
    // ============================================

    /**
     * Muestra un mensaje narrativo cuando se crea el personaje
     */
    private void mostrarMensajeCreacion() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║           ¡UN NUEVO HÉROE HA SURGIDO!             ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("\n✨ " + nombre + " emerge de las sombras de Aether...");
        System.out.println("📜 Clase elegida: " + tipo.name() + " - " + tipo.getRol());
        System.out.println("⚔️  Su destino está por escribirse...\n");
    }


    // ============================================
    // GETTERS (ACCESO A INFORMACIÓN)
    // ============================================

    public String getNombre() {
        return nombre;
    }

    public TipoPersonaje getTipo() {
        return tipo;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getEnergia() {
        return energia;
    }

    public int getEnergiaMaxima() {
        return energiaMaxima;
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

    public int getExperiencia() {
        return experiencia;
    }

    public int getExperienciaParaSiguienteNivel() {
        return experienciaParaSiguienteNivel;
    }

    public int getPosicionX() {
        return posicionX;
    }

    public int getPosicionY() {
        return posicionY;
    }

    public List<String> getInventario() {
        // Retornamos una copia para mantener encapsulamiento
        return new ArrayList<>(inventario);
    }

    public int getCantidadObjetosEnInventario() {
        return inventario.size();
    }

    public int getCapacidadInventario() {
        return capacidadInventario;
    }


    // ============================================
    // SETTERS (MODIFICACIÓN CONTROLADA)
    // ============================================

    /**
     * Modifica el nombre del personaje
     * @param nombre Nuevo nombre
     */
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            String nombreAnterior = this.nombre;
            this.nombre = nombre;
            System.out.println("💬 " + nombreAnterior + " ahora se hace llamar: " + nombre);
        } else {
            System.out.println("❌ El nombre no puede estar vacío");
        }
    }

    /**
     * Modifica la vida de forma controlada
     * No permite que la vida sea negativa o supere el máximo
     * @param vida Nueva cantidad de vida
     */
    public void setVida(int vida) {
        if (vida < 0) {
            this.vida = 0;
        } else if (vida > this.vidaMaxima) {
            this.vida = this.vidaMaxima;
        } else {
            this.vida = vida;
        }
    }

    /**
     * Modifica la energía de forma controlada
     * @param energia Nueva cantidad de energía
     */
    public void setEnergia(int energia) {
        if (energia < 0) {
            this.energia = 0;
        } else if (energia > this.energiaMaxima) {
            this.energia = this.energiaMaxima;
        } else {
            this.energia = energia;
        }
    }


    // ============================================
    // COMPORTAMIENTOS PRINCIPALES
    // ============================================

    /**
     * COMPORTAMIENTO 1: Mostrar estado completo del personaje
     * Descripción narrativa: El héroe examina su condición actual,
     * revisando sus heridas, energía restante y progreso en su aventura.
     */
    public void mostrarEstado() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║              ESTADO DEL PERSONAJE                  ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        // Información básica
        System.out.println("\n👤 IDENTIDAD:");
        System.out.println("   Nombre: " + nombre);
        System.out.println("   Clase:  " + tipo.name() + " (" + tipo.getRol() + ")");
        System.out.println("   Nivel:  " + nivel);

        // Estadísticas de combate
        System.out.println("\n⚔️  ESTADÍSTICAS DE COMBATE:");
        System.out.println("   Vida:    " + vida + "/" + vidaMaxima + " HP " +
                obtenerBarraProgreso(vida, vidaMaxima));
        System.out.println("   Energía: " + energia + "/" + energiaMaxima + " EP " +
                obtenerBarraProgreso(energia, energiaMaxima));
        System.out.println("   Ataque:  " + ataque);
        System.out.println("   Defensa: " + defensa);

        // Progresión
        System.out.println("\n📊 PROGRESIÓN:");
        System.out.println("   Experiencia: " + experiencia + "/" +
                experienciaParaSiguienteNivel + " XP " +
                obtenerBarraProgreso(experiencia, experienciaParaSiguienteNivel));

        // Posición
        System.out.println("\n🗺️  UBICACIÓN:");
        System.out.println("   Posición: (" + posicionX + ", " + posicionY + ")");

        // Inventario
        System.out.println("\n🎒 INVENTARIO:");
        System.out.println("   Objetos: " + inventario.size() + "/" + capacidadInventario);
        if (inventario.isEmpty()) {
            System.out.println("   (Vacío)");
        } else {
            for (int i = 0; i < inventario.size(); i++) {
                System.out.println("   " + (i + 1) + ". " + inventario.get(i));
            }
        }

        System.out.println("\n════════════════════════════════════════════════════\n");
    }

    /**
     * Método auxiliar para crear barras de progreso visuales
     */
    private String obtenerBarraProgreso(int actual, int maximo) {
        int porcentaje = (int)((actual * 100.0) / maximo);
        int barras = porcentaje / 10;  // 10 barras máximo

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
     * COMPORTAMIENTO 2: Atacar
     * Descripción narrativa: El héroe desenvaina su arma y lanza un ataque
     * poderoso hacia sus enemigos. El tipo de ataque varía según su clase.
     *
     * @return Mensaje describiendo el ataque
     */
    public String atacar() {
        // Verificar si tiene energía suficiente
        if (this.energia < 10) {
            return "❌ " + nombre + " está demasiado exhausto para atacar. (Energía: " +
                    energia + "/10 necesaria)";
        }

        // Consumir energía
        this.energia -= 10;

        // Mensaje de ataque según el tipo
        String mensajeAtaque = "";
        switch (tipo) {
            case GUERRERO:
                mensajeAtaque = "⚔️  " + nombre + " blande su espada con fuerza brutal!";
                break;
            case MAGO:
                mensajeAtaque = "✨ " + nombre + " conjura un devastador hechizo arcano!";
                break;
            case ARQUERO:
                mensajeAtaque = "🏹 " + nombre + " dispara una flecha certera!";
                break;
            case ASESINO:
                mensajeAtaque = "🗡️  " + nombre + " ataca desde las sombras con sus dagas!";
                break;
        }

        mensajeAtaque += "\n   💥 Daño potencial: " + ataque + " puntos";
        mensajeAtaque += "\n   ⚡ Energía restante: " + energia + "/" + energiaMaxima;

        return mensajeAtaque;
    }


    /**
     * COMPORTAMIENTO 3: Moverse por el mundo
     * Descripción narrativa: El personaje avanza valientemente por las tierras
     * de Aether, explorando nuevos territorios y enfrentando lo desconocido.
     *
     * @param direccion Dirección del movimiento (norte, sur, este, oeste)
     * @param pasos Cantidad de pasos a dar
     * @return Mensaje describiendo el movimiento
     */
    public String mover(String direccion, int pasos) {
        // Verificar energía
        int energiaNecesaria = pasos * 2;
        if (this.energia < energiaNecesaria) {
            return "❌ " + nombre + " está demasiado cansado para moverse " + pasos +
                    " pasos. (Necesita " + energiaNecesaria + " EP, tiene " + energia + " EP)";
        }

        // Consumir energía
        this.energia -= energiaNecesaria;

        // Actualizar posición según la dirección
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
                return "❌ Dirección no válida. Usa: norte, sur, este, oeste";
        }

        String mensaje = "🚶 " + nombre + " avanza " + pasos + " pasos hacia el " + direccion + ".\n";
        mensaje += "   📍 Nueva posición: (" + posicionX + ", " + posicionY + ")\n";
        mensaje += "   ⚡ Energía restante: " + energia + "/" + energiaMaxima;

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 4: Recolectar un objeto
     * Descripción narrativa: El héroe encuentra un objeto valioso en su camino
     * y lo guarda cuidadosamente en su inventario para usarlo más adelante.
     *
     * @param objeto Nombre del objeto a recolectar
     * @return Mensaje describiendo la recolección
     */
    public String recolectar(String objeto) {
        // Verificar capacidad del inventario
        if (inventario.size() >= capacidadInventario) {
            return "❌ Inventario lleno! " + nombre + " no puede cargar más objetos. " +
                    "(" + inventario.size() + "/" + capacidadInventario + ")";
        }

        // Añadir al inventario
        inventario.add(objeto);

        String mensaje = "✅ " + nombre + " ha recolectado: " + objeto + "\n";
        mensaje += "   🎒 Objetos en inventario: " + inventario.size() + "/" + capacidadInventario;

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 5: Usar un objeto del inventario
     * Descripción narrativa: El héroe saca un objeto de su mochila
     * y lo utiliza para obtener sus beneficios.
     *
     * @param indice Posición del objeto en el inventario (0 a n-1)
     * @return Mensaje describiendo el uso del objeto
     */
    public String usarObjeto(int indice) {
        if (indice < 0 || indice >= inventario.size()) {
            return "❌ No hay ningún objeto en la posición " + indice;
        }

        String objeto = inventario.get(indice);
        inventario.remove(indice);

        // Simular efecto del objeto
        String mensaje = "🔮 " + nombre + " usa: " + objeto + "\n";

        // Efectos básicos según el nombre del objeto (simulación)
        if (objeto.toLowerCase().contains("poción") || objeto.toLowerCase().contains("vida")) {
            int curacion = 30;
            int vidaAnterior = this.vida;
            this.vida = Math.min(this.vida + curacion, this.vidaMaxima);
            mensaje += "   ❤️  Vida restaurada: +" + (this.vida - vidaAnterior) + " HP";
        } else if (objeto.toLowerCase().contains("energía") || objeto.toLowerCase().contains("mana")) {
            int recuperacion = 20;
            int energiaAnterior = this.energia;
            this.energia = Math.min(this.energia + recuperacion, this.energiaMaxima);
            mensaje += "   ⚡ Energía restaurada: +" + (this.energia - energiaAnterior) + " EP";
        } else {
            mensaje += "   ✨ Efecto desconocido...";
        }

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 6: Descansar
     * Descripción narrativa: El héroe se toma un momento para recuperar
     * fuerzas, restaurando su vida y energía bajo las estrellas de Aether.
     *
     * @return Mensaje describiendo el descanso
     */
    public String descansar() {
        int vidaRecuperada = (int)(this.vidaMaxima * 0.3);
        int energiaRecuperada = (int)(this.energiaMaxima * 0.5);

        int vidaAnterior = this.vida;
        int energiaAnterior = this.energia;

        this.vida = Math.min(this.vida + vidaRecuperada, this.vidaMaxima);
        this.energia = Math.min(this.energia + energiaRecuperada, this.energiaMaxima);

        String mensaje = "😴 " + nombre + " descansa bajo las estrellas de Aether...\n";
        mensaje += "   ❤️  Vida recuperada: +" + (this.vida - vidaAnterior) + " HP\n";
        mensaje += "   ⚡ Energía recuperada: +" + (this.energia - energiaAnterior) + " EP\n";
        mensaje += "   💤 " + nombre + " se siente renovado!";

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 7: Ganar experiencia
     * Descripción narrativa: El héroe aprende de sus batallas y crece más fuerte.
     *
     * @param cantidad Cantidad de experiencia ganada
     * @return Mensaje describiendo la ganancia de experiencia
     */
    public String ganarExperiencia(int cantidad) {
        if (cantidad <= 0) {
            return "❌ La cantidad de experiencia debe ser positiva";
        }

        this.experiencia += cantidad;

        String mensaje = "📚 " + nombre + " gana " + cantidad + " puntos de experiencia!\n";
        mensaje += "   📊 Experiencia total: " + experiencia + "/" + experienciaParaSiguienteNivel + " XP";

        // Verificar si sube de nivel
        if (this.experiencia >= this.experienciaParaSiguienteNivel) {
            mensaje += "\n\n" + subirNivel();
        }

        return mensaje;
    }


    /**
     * Método privado: Subir de nivel
     * Mejora las estadísticas del personaje
     */
    private String subirNivel() {
        this.nivel++;
        this.experiencia -= this.experienciaParaSiguienteNivel;
        this.experienciaParaSiguienteNivel = (int)(this.experienciaParaSiguienteNivel * 1.5);

        // Guardar estadísticas anteriores
        int vidaMaximaAnterior = this.vidaMaxima;
        int energiaMaximaAnterior = this.energiaMaxima;
        int ataqueAnterior = this.ataque;
        int defensaAnterior = this.defensa;

        // Aumentar estadísticas
        this.vidaMaxima += 20;
        this.energiaMaxima += 10;
        this.ataque += 5;
        this.defensa += 3;

        // Restaurar vida y energía al máximo
        this.vida = this.vidaMaxima;
        this.energia = this.energiaMaxima;

        String mensaje = "╔════════════════════════════════════════════════════╗\n";
        mensaje += "║          ⭐ ¡NIVEL SUPERIOR! ⭐                    ║\n";
        mensaje += "╚════════════════════════════════════════════════════╝\n";
        mensaje += "\n🎉 " + nombre + " alcanza el nivel " + nivel + "!\n";
        mensaje += "\n📈 MEJORAS DE ESTADÍSTICAS:\n";
        mensaje += "   ❤️  Vida máxima:    " + vidaMaximaAnterior + " → " + vidaMaxima + " (+" + (vidaMaxima - vidaMaximaAnterior) + ")\n";
        mensaje += "   ⚡ Energía máxima: " + energiaMaximaAnterior + " → " + energiaMaxima + " (+" + (energiaMaxima - energiaMaximaAnterior) + ")\n";
        mensaje += "   ⚔️  Ataque:         " + ataqueAnterior + " → " + ataque + " (+" + (ataque - ataqueAnterior) + ")\n";
        mensaje += "   🛡️  Defensa:        " + defensaAnterior + " → " + defensa + " (+" + (defensa - defensaAnterior) + ")\n";
        mensaje += "\n✨ ¡Vida y energía completamente restauradas!";

        return mensaje;
    }


    /**
     * COMPORTAMIENTO 8: Recibir daño
     * Descripción narrativa: El héroe es golpeado por un ataque enemigo.
     * Su armadura absorbe parte del daño, pero aún sufre heridas.
     *
     * @param dano Cantidad de daño recibido antes de aplicar defensa
     * @return Mensaje describiendo el daño recibido
     */
    public String recibirDano(int dano) {
        // La defensa reduce el daño (50% de efectividad)
        int danoReducido = dano - (this.defensa / 2);
        if (danoReducido < 1) {
            danoReducido = 1;  // Siempre recibe al menos 1 de daño
        }

        int vidaAnterior = this.vida;
        this.vida = Math.max(0, this.vida - danoReducido);
        int vidaPerdida = vidaAnterior - this.vida;

        String mensaje = "💔 " + nombre + " recibe un golpe!\n";
        mensaje += "   🛡️  Defensa: " + dano + " → " + danoReducido + " (-" + (dano - danoReducido) + " bloqueado)\n";
        mensaje += "   ❤️  Vida: " + vidaAnterior + " → " + this.vida + " (-" + vidaPerdida + " HP)";

        if (this.vida == 0) {
            mensaje += "\n\n💀 " + nombre + " ha caído en combate...";
        } else if (this.vida < this.vidaMaxima * 0.3) {
            mensaje += "\n   ⚠️  ¡ADVERTENCIA! Vida crítica!";
        }

        return mensaje;
    }


    /**
     * Verifica si el personaje está vivo
     * @return true si está vivo, false si está muerto
     */
    public boolean estaVivo() {
        return this.vida > 0;
    }


    /**
     * Obtiene un resumen breve del personaje
     * @return String formateado
     */
    @Override
    public String toString() {
        return nombre + " [" + tipo.name() + " Nv." + nivel + "] " +
                "HP:" + vida + "/" + vidaMaxima + " EP:" + energia + "/" + energiaMaxima;
    }
}