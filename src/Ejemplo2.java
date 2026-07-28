import javax.swing.JOptionPane;

public class Ejemplo2 {
    public static void main(String[] args) {

        int numero = Integer.parseInt(
                JOptionPane.showInputDialog("Ingresa un número"));

        int i = 1;
        String tabla = "";

        do {
            tabla += numero + " x " + i + " = " + (numero * i) + "\n";
            i++;
        } while (i <= 10);

        JOptionPane.showMessageDialog(null, tabla);
    }
}