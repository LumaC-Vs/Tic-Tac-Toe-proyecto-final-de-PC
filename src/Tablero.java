/**
 * Lógica del tablero de Tic Tac Toe
 * Maneja el estado del juego y validaciones
 */

public class Tablero {

    private final char[][] tablero = new char[3][3];

    /**
     * Constructor - inicializa el tablero vacío
     */
    public Tablero() { //Iniciliza el tablero vacío
        for (int i = 0; i < 3; i++) { //Recorre filas
            for (int j = 0; j < 3; j++) { //Recorre columnas
                tablero[i][j] = ' '; //Inicializa la casilla como vacía
            }
        }
    }

    /**
     * Reinicia el tablero, todas las casillas vacías
     */
    public void reiniciar() { // Reinicia el tablero
        for (int i = 0; i < 3; i++) { 
            for (int j = 0; j < 3; j++) { 
                tablero[i][j] = ' '; //Vacía todas las casillas
            }
        }
    }

    /**
     * Verifica si un movimiento es válido
     * Debe estar en rango y la casilla vacía
     */
    public boolean movimientoValido(int fila, int col) { //Verifica que el movimiento sea válido
        return fila >= 0 && fila < 3 && //Verfica que la jugada esté dentro del rango
               col >= 0 && col < 3 && //Verfica que la jugada esté dentro de los limites
               tablero[fila][col] == ' '; //Si cumple verifica que la casilla esté vacía
    }

    /**
     * Marca una casilla con el símbolo del jugador
     */
    public void marcar(int fila, int col, char jugador) { //Marca la casiila con el simbolo del jugador
        tablero[fila][col] = jugador; //Asigna el simbolo de jugador a la casilla asignada por el mismo
    }

    /**
     * Verifica si el tablero está lleno
     */
    public boolean estaLleno() {
        for (int i = 0; i < 3; i++) {  
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == ' ') { //Si encuentra una casilla vacía 
                    return false; //Retorna falso pq no está lleno
                }
            }
        }
        return true; //Si no encuentra casillas vacías retorna true pq está lleno
    }

    /**
     * Verifica si un jugador ganó
     * Revisa filas, columnas y diagonales
     */
    public boolean hayGanador(char jugador) {
        
        // Revisar filas 
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] == jugador && 
                tablero[i][1] == jugador &&
                tablero[i][2] == jugador) {
                return true; //Si esto se cumple retorna true (hay ganador)
            }
        }

        // Revisar columnas
        for (int j = 0; j < 3; j++) {
            if (tablero[0][j] == jugador &&
                tablero[1][j] == jugador &&
                tablero[2][j] == jugador) {
                return true; //Si esto se cumple retorna true (hay ganador)
            }
        }

        // Revisar diagonal principal
        if (tablero[0][0] == jugador &&
            tablero[1][1] == jugador &&
            tablero[2][2] == jugador) {
            return true;
        }
        
        // Revisar diagonal secundaria
        if (tablero[0][2] == jugador &&
            tablero[1][1] == jugador &&
            tablero[2][0] == jugador) {
            return true; //Si esto se cumple retorna true (hay ganador)
        }

        return false; // Si no se cumple no hay ganador
    }

    /**
     * Devuelve la matriz del tablero
     * Para que la IA pueda leerlo
     */
    public char[][] getTablero() {
        return tablero;
    }
}