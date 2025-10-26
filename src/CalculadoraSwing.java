import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculadoraSwing extends JFrame implements ActionListener {
    private JTextField campoTexto;
    private double num1, num2, resultado;
    private char operador;

    public CalculadoraSwing() {
        setTitle("Calculadora");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        campoTexto = new JTextField();
        campoTexto.setEditable(false);
        campoTexto.setFont(new Font("Arial", Font.BOLD, 24));
        add(campoTexto, BorderLayout.NORTH);

        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new GridLayout(4, 4, 10, 10));

        String[] botoes = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String texto : botoes) {
            JButton botao = new JButton(texto);
            botao.setFont(new Font("Arial", Font.BOLD, 20));
            botao.addActionListener(this);
            painelBotoes.add(botao);
        }

        add(painelBotoes, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        if ((comando.charAt(0) >= '0' && comando.charAt(0) <= '9')) {
            campoTexto.setText(campoTexto.getText() + comando);
        } else if (comando.charAt(0) == 'C') {
            campoTexto.setText("");
            num1 = num2 = resultado = 0;
        } else if (comando.charAt(0) == '=') {
            num2 = Double.parseDouble(campoTexto.getText());
            switch (operador) {
                case '+':
                    resultado = num1 + num2;
                    break;
                case '-':
                    resultado = num1 - num2;
                    break;
                case '*':
                    resultado = num1 * num2;
                    break;
                case '/':
                    if (num2 != 0)
                        resultado = num1 / num2;
                    else {
                        campoTexto.setText("Erro");
                        return;
                    }
                    break;
            }
            campoTexto.setText(String.valueOf(resultado));
        } else {
            num1 = Double.parseDouble(campoTexto.getText());
            operador = comando.charAt(0);
            campoTexto.setText("");
        }
    }

    public static void main(String[] args) {
        new CalculadoraSwing();
    }
}