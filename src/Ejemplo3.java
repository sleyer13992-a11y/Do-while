import javax.swing.JOptionPane;

public class Ejemplo3 {
    public static void main(String[] args) {

        int numero;
        int suma = 0;

        do {
            numero = Integer.parseInt(
                    JOptionPane.showInputDialog("Ingresa un número (0 para terminar)"));
            suma += numero;
        } while (numero != 0);

        JOptionPane.showMessageDialog(null,
                "La suma total es: " + suma);
    }
}