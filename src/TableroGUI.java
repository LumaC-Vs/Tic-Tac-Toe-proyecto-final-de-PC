import javax.swing.*; //Trae las clases de Swing, permite usar ventanas y botones
import java.awt.*;    //Importa las clases de AWT, que permite diseñar la interfaz gráfica

/**
 * Interfaz gráfica del tablero de juego
 * Maneja los turnos y la lógica del juego
 */
public class TableroGUI extends JFrame { //Crea la clase y extiende JFrame para crear una ventana gráfica

    // Atributos
    private JButton[][] botones = new JButton[3][3];  // Botones del tablero
    private Tablero tablero = new Tablero();          // Lógica y visual del juego
    private char jugadorActual = 'X';                 // Se define el jugador inicial
    private boolean vsPC;                             // Modo contra PC

    /**
     * Constructor - crea la ventana del tablero
     */
    public TableroGUI(boolean vsPC) { //Recibe si se juega contra la PC
        this.vsPC = vsPC; //Asigna el modo de juego

        // Configuración de la ventana
        setTitle("Tic Tac Toe"); //Título
        setSize(350, 400); //Tamaño
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cierra el programa al cerrar la ventana
        setLocationRelativeTo(null); //Centra la ventana

        // Diseño en cuadrícula 3x3
        setLayout(new GridLayout(3, 3)); //Diseño de la cuadricula 3x3 con Gridlayout

        // Crear los 9 botones del tablero
        for (int i = 0; i < 3; i++) { //Crea filas
            for (int j = 0; j < 3; j++) { //Crea columnas
                JButton btn = new JButton(""); //Crea un botón vacío anidado los bucles
                btn.setFont(new Font("Arial", Font.BOLD, 40)); //Fuente y tamaño del texto del botón

                final int fila = i; // Guarda el valor de la fila actual
                final int col = j; // Guarda el valor de la columna actual

                // Acción cuando se hace clic en un botón
                btn.addActionListener(e -> jugarTurno(fila, col)); //Llama al método jugarTurno con la fila y columna del botón
                botones[i][j] = btn; //Guarda el botón en la matriz de botones
                add(btn); //Agrega el botón a la ventana
            }
        }

        setVisible(true); //Hace visible la ventana
    }

    /**
     * Maneja el turno de un jugador
     */
    private void jugarTurno(int fila, int col) { 
        // Validar que el movimiento sea válido
        if (!tablero.movimientoValido(fila, col)) { //Si el movimiento no es válido
    JOptionPane.showMessageDialog(this, "Esa casilla ya está ocupada.", 
            "Movimiento inválido", JOptionPane.WARNING_MESSAGE); //Muestra un mensaje de advertencia
    return;
}


        // Colocar la marca en el botón
        botones[fila][col].setText(String.valueOf(jugadorActual)); // Muestra el símbolo del jugador actual
        tablero.marcar(fila, col, jugadorActual); // Actualiza la lógica del tablero

        // Verificar si ganó
        if (tablero.hayGanador(jugadorActual)) { //Si hay un ganador
            Estadisticas.getInstancia().registrarVictoria(jugadorActual); //Registra la victoria en estadísticas
            mostrarFin("¡Ganó " + jugadorActual + "!"); //Muestra mensaje de victoria
            return;
        }

        // Verificar si hay empate
        if (tablero.estaLleno()) { //Si el tablero está lleno
            Estadisticas.getInstancia().registrarEmpate(); //Registra el empate en estadísticas
            mostrarFin("¡Empate!"); //Muestra mensaje de empate
            return;
        }

        // Cambiar de jugador actual
        jugadorActual = (jugadorActual == 'X') ? 'O' : 'X'; 

        // Si es contra PC y le toca a O, que juegue la computadora
        if (vsPC && jugadorActual == 'O') turnoComputadora();
    }

    /**
     * Turno de la computadora
     */
    private void turnoComputadora() {
        // Obtener movimiento válido de la IA
        int[] mov = IA.obtenerMovimiento(tablero);

        int fila = mov[0]; //Extrae fila
        int col = mov[1];  //Extrae columna

        // Colocar la marca de la computadora
        botones[fila][col].setText("O"); //Muestra la O en el botón
        tablero.marcar(fila, col, 'O'); //Actualiza la lógica del tablero

        // Verificar si ganó la computadora
        if (tablero.hayGanador('O')) {
            Estadisticas.getInstancia().registrarVictoriaIA();
            mostrarFin("¡La computadora ganó!");
            return;
        }

        // Verificar empate
        if (tablero.estaLleno()) {
            Estadisticas.getInstancia().registrarEmpate();
            mostrarFin("¡Empate!");
            return;
        }

        // Volver al jugador X
        jugadorActual = 'X';
    }

    /**
     * Muestra mensaje final y vuelve al menú
     */
    private void mostrarFin(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
        new MenuGUI();
        dispose();
    }
}