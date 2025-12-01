import javax.swing.JOptionPane;

public class Calculadora {
    public static void main(String[] args) {

        try {
            double n1 = Double.parseDouble(
                JOptionPane.showInputDialog("digite o primeiro numero:")
            );

            double n2 = Double.parseDouble(
                JOptionPane.showInputDialog("digite o segundo numero:")
            );

            String[] opcoes = { "+", "-", "×", "÷" };

            int escolha = JOptionPane.showOptionDialog(
                null,
                "Escolha a operação:",
                "Calculadora",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                opcoes,
                opcoes[0]
            );

            double resultado = 0;
            String operacao = opcoes[escolha];

            if (operacao.equals("÷") && n2 == 0) {
                JOptionPane.showMessageDialog(null, "Erro: divisão por zero!");
                return;
            }

            switch (operacao) {
                case "+": resultado = n1 + n2; break;
                case "-": resultado = n1 - n2; break;
                case "×": resultado = n1 * n2; break;
                case "÷": resultado = n1 / n2; break;
            }

            JOptionPane.showMessageDialog(null,
                "Operação: " + operacao +
                "\nResultado: " + resultado
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "invalido digite apenas numeros.");
        }
    }
}
