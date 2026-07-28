import javax.swing.JOptionPane;

public class Ejemplo1 {
    public static void main(String[] args) {

        int contador = 1;
        String resultado = "";

        do {
            resultado += contador + "\n";
            contador++;
        } while (contador <= 10);

        JOptionPane.showMessageDialog(null, resultado);
    }
}