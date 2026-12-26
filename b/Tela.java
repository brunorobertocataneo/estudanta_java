import javax.swing.JOptionPane;

public class Tela {
    public static void main(String[] args) {
        String nome = JOptionPane.showInputDialog("Digite seu nome: ");
        if (nome == null || nome.isBlank()) {
            return;
        }
        JOptionPane.showMessageDialog(null, "Olá, " + nome.strip());
    }

}
