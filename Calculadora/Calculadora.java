/**
 * Classe que implementa a lógica da calculadora.
 */
public class Calculadora {

    /**
     * Realiza uma operação aritmética entre dois operandos.
     * @param operador1 Primeiro operando
     * @param operador2 Segundo operando
     * @param operacao Operação: "+", "-", "*", "/"
     * @return Resultado da operação
     * @throws ArithmeticException Caso haja divisão por zero
     */
    public double calcular(double operador1, double operador2, String operacao) throws ArithmeticException {
        return switch (operacao) {
            case "+" -> operador1 + operador2;
            case "-" -> operador1 - operador2;
            case "*" -> operador1 * operador2;
            case "/" -> {
                if (operador2 == 0) {
                    throw new ArithmeticException("Divisão por zero");
                }
                yield operador1 / operador2;
            }
            default -> throw new IllegalArgumentException("Operação inválida");
        };
    }
}
