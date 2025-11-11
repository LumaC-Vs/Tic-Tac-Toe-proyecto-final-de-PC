/**
 * Clase Singleton para manejar estadísticas del juego
 * Registra victorias y empates
 */
public class Estadisticas {
    
    // Instancia única (patrón Singleton)
    private static Estadisticas instancia = new Estadisticas();
    
    /**
     * Obtiene la instancia única
     */
    public static Estadisticas getInstancia() {
        return instancia;
    }
    
    // Contadores de estadísticas
    private int victoriasX = 0;
    private int victoriasO = 0;
    private int victoriasIA = 0;
    private int empates = 0;

    /**
     * Registra victoria de X o O
     */
    public void registrarVictoria(char jugador) {
        if (jugador == 'X') {
            victoriasX++;
        } else if (jugador == 'O') {
            victoriasO++;
        }
    }

    /**
     * Registra victoria de la computadora
     */
    public void registrarVictoriaIA() {
        victoriasIA++;
    }

    /**
     * Registra un empate
     */
    public void registrarEmpate() {
        empates++;
    }

    /**
     * Devuelve el texto con las estadísticas
     */
    public String obtenerTexto() {
        return "Victorias:\n" +
               "Victorias de X: " + victoriasX + "\n" +
               "Victorias de O: " + victoriasO + "\n" +
               "Victorias de la computadora: " + victoriasIA + "\n" +
               "\nEmpates: " + empates + "\n" +
               "Partidas jugadas: " + (victoriasX + victoriasO + victoriasIA + empates);
    }
}