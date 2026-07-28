import javax.swing.JOptionPane;

public class Ejemplo4 {
    public static void main(String[] args) {

        int opcion;

        do {

            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "MENÚ\n"
                            + "1. Saludar\n"
                            + "2. Mostrar mensaje\n"
                            + "3. Salir\n\n"
                            + "Elige una opción"));

            switch (opcion) {
                case 1:
                    JOptionPane.showMessageDialog(null, "¡Hola! Bienvenido.");
                    break;

                case 2:
                    JOptionPane.showMessageDialog(null,
                            "Estás aprendiendo do-while con JOptionPane.");
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null, "Hasta luego.");
                    break;

                default:
                    JOptionPane.showMessageDialog(null,
                            "Opción no válida.");
            }

        } while (opcion != 3);
    }
}