import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * Calculadora simples, bonita e funcional, mostrando toda a conta no display.
 */
public class CalculadoraGUI extends JFrame implements ActionListener {
    private JTextField display;
    private String operador1 = "";
    private String operador2 = "";
    private String operacao = "";
    private boolean operacaoSelecionada = false;
    private final Calculadora calculadora = new Calculadora();

    public CalculadoraGUI() {
        setTitle("Calculadora");
        setSize(320, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Display
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("SansSerif", Font.PLAIN, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Painel de botões
        JPanel painelBotoes = new JPanel(new GridLayout(5, 4, 8, 8));
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        painelBotoes.setBackground(Color.WHITE);

        String[] botoes = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "C", "+",
            "←", "±", "=", ""
        };

        for (String texto : botoes) {
            if (texto.isEmpty()) {
                painelBotoes.add(new JLabel()); // espaço vazio
                continue;
            }
            JButton botao = new JButton(texto);
            botao.setFont(new Font("SansSerif", Font.BOLD, 20));
            botao.setFocusPainted(false);
            botao.setBackground(new Color(230, 230, 230));
            botao.setForeground(Color.BLACK);

            // Destacar botões de operação
            if ("+-*/=".contains(texto)) {
                botao.setBackground(new Color(100, 149, 237)); // cornflower blue
                botao.setForeground(Color.WHITE);
            } else if ("C←±".contains(texto)) {
                botao.setBackground(new Color(220, 20, 60)); // crimson
                botao.setForeground(Color.WHITE);
            }

            botao.addActionListener(this);
            painelBotoes.add(botao);
        }

        setLayout(new BorderLayout());
        add(display, BorderLayout.NORTH);
        add(painelBotoes, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        try {
            if (comando.matches("[0-9]")) {
                if (!operacaoSelecionada) {
                    operador1 += comando;
                } else {
                    operador2 += comando;
                }
                display.setText(operador1 + (operacaoSelecionada ? " " + operacao + " " : "") + operador2);
            } else if (comando.equals(".")) {
                if (!operacaoSelecionada) {
                    if (!operador1.contains(".")) {
                        operador1 += operador1.isEmpty() ? "0." : ".";
                    }
                } else {
                    if (!operador2.contains(".")) {
                        operador2 += operador2.isEmpty() ? "0." : ".";
                    }
                }
                display.setText(operador1 + (operacaoSelecionada ? " " + operacao + " " : "") + operador2);
            } else if ("+-*/".contains(comando)) {
                if (!operador1.isEmpty()) {
                    if (!operador2.isEmpty()) {
                        calcularResultado();
                    }
                    operacao = comando;
                    operacaoSelecionada = true;
                    operador2 = "";
                    display.setText(operador1 + " " + operacao + " ");
                }
            } else if (comando.equals("=")) {
                calcularResultado();
            } else if (comando.equals("C")) {
                limpar();
            } else if (comando.equals("←")) {
                apagarUltimo();
                display.setText(operador1 + (operacaoSelecionada ? " " + operacao + " " : "") + operador2);
            } else if (comando.equals("±")) {
                trocarSinal();
                display.setText(operador1 + (operacaoSelecionada ? " " + operacao + " " : "") + operador2);
            }
        } catch (ArithmeticException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            limpar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            limpar();
        }
    }

    private void calcularResultado() {
        if (!operador1.isEmpty() && !operador2.isEmpty() && !operacao.isEmpty()) {
            double num1 = Double.parseDouble(operador1);
            double num2 = Double.parseDouble(operador2);
            double resultado = calculadora.calcular(num1, num2, operacao);
            operador1 = String.valueOf(resultado);
            display.setText(operador1);
            operador2 = "";
            operacao = "";
            operacaoSelecionada = false;
        }
    }

    private void limpar() {
        operador1 = "";
        operador2 = "";
        operacao = "";
        operacaoSelecionada = false;
        display.setText("");
    }

    private void apagarUltimo() {
        if (operacaoSelecionada) {
            if (!operador2.isEmpty()) {
                operador2 = operador2.substring(0, operador2.length() - 1);
            }
        } else {
            if (!operador1.isEmpty()) {
                operador1 = operador1.substring(0, operador1.length() - 1);
            }
        }
    }

    private void trocarSinal() {
        if (operacaoSelecionada) {
            if (!operador2.isEmpty()) {
                double val = Double.parseDouble(operador2) * -1;
                operador2 = String.valueOf(val);
            }
        } else {
            if (!operador1.isEmpty()) {
                double val = Double.parseDouble(operador1) * -1;
                operador1 = String.valueOf(val);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculadoraGUI calc = new CalculadoraGUI();
            calc.setVisible(true);
        });
    }
}
