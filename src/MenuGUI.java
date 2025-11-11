import javax.swing.*;  //Trae las clases de Swing, permite usar ventanas y botones
import java.awt.*; //Importa las clases de AWT, que permite diseñar la interfaz gráfica

/**
 * Menú principal del juego
 * Permite seleccionar modo de juego y ver estadísticas
 */
public class MenuGUI extends JFrame { //Crea la clase y extiende JFrame para crear una ventana gráfica
    
    /**
     * Constructor - crea la ventana del menú
     */
    public MenuGUI() { //Se ejecutta el constructor al crear una instancia de MenuGUI
        setTitle("Menú Principal"); //Título de la ventana
        setSize(300, 350);  //Tamaño de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //Al cerrar la ventana, se cierra el programa
        setLocationRelativeTo(null); //Centra la ventana en la pantalla

        setLayout(new GridLayout(4, 1, 10, 10)); //Diseño en cuadrícula de 4 filas y 1 columna, con espacio de 10px entre botones

        JButton btnPVP = new JButton("Jugador vs Jugador"); //Botón para modo jugador vs jugador
        JButton btnPC = new JButton("Jugador vs Computadora"); //Botón para modo contra la PC
        JButton btnStats = new JButton("Ver Estadísticas");   //Botón para ver estadísticas
        JButton btnSalir = new JButton("Salir"); //Botón para salir del juego

        btnPVP.addActionListener(e -> { //Acción al hacer clic en el botón PVP
           @SuppressWarnings("unused")  
           TableroGUI tableroGUI = new TableroGUI(false); //Crea una ventana de juego contra otro jugador
            dispose(); //Cierra el menú
        });

        btnPC.addActionListener(e -> { //Acción al hacer clic en el botón contra la PC
        @SuppressWarnings("unused")
        TableroGUI tableroGUI = new TableroGUI(true); //Crea una ventana de juego contra la computadora
            dispose();
        });

        btnStats.addActionListener(e -> { //Acción de hacer clic en el botón de estadisticas
            JOptionPane.showMessageDialog( //Muestra un cuadro de diálogo con las estadísticas del juego
                    this, // Muestra el mensaje sobre el menu
                    Estadisticas.getInstancia().obtenerTexto(), //Obtiene el texto de estadísticas
                    "Estadísticas", //Título de la ventana
                    JOptionPane.INFORMATION_MESSAGE //Tipo de mensaje (informativo)
            );
        });

        btnSalir.addActionListener(e -> System.exit(0)); //

        add(btnPVP);  //Inserta los botones en la ventana
        add(btnPC);
        add(btnStats);
        add(btnSalir);

        setVisible(true); //Hace visible la ventana
    }
}