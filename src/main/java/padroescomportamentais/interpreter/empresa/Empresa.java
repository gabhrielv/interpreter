package padroescomportamentais.interpreter.empresa;

public class Empresa {

    public static String formula = "horasTrabalhadas * 50 + bonus";

    public static double calcularSalario(double horasTrabalhadas, double bonus) {
        String expressao;
        expressao = formula.replace("horasTrabalhadas", Double.toString(horasTrabalhadas));
        expressao = expressao.replace("bonus", Double.toString(bonus));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}

