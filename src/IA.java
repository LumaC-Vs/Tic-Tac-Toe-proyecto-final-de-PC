/**Inteligencia artificial para el juego
 * Genera movimientos aleatorios para la computadora
 */
public class IA {

    /**
     * Obtiene un movimiento válido para la computadora
     * Busca una casilla vacía aleatoriamente
     */
    public static int[] obtenerMovimiento(Tablero tablero) {
        char[][] t = tablero.getTablero(); // Obtener matriz del tablero

        // Si está lleno, no hay movimiento
        if (tablero.estaLleno()) {
            return null;
        }

        // Buscar casilla vacía aleatoriamente
        while (true) {
            int fila = (int) (Math.random() * 3); // Fila aleatoria 0-2
            int col = (int) (Math.random() * 3);  // Columna aleatoria 0-2

            if (t[fila][col] == ' ') { // Si está vacía
                return new int[]{fila, col};
            }
        }
    }
}
