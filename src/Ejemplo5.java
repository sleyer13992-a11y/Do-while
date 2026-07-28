import javax.swing.JOptionPane;

public class Ejemplo5 {
    public static void main(String[] args) {

        String contraseña = "java123";
        String intento;

        do {

            intento = JOptionPane.showInputDialog(
                    "Ingresa la contraseña");

            if (!intento.equals(contraseña)) {
                JOptionPane.showMessageDialog(null,
                        "Contraseña incorrecta.");
            }

        } while (!intento.equals(contraseña));

        JOptionPane.showMessageDialog(null,
                "¡Acceso permitido!");
    }
}