package padroescomportamentais.interpreter.empresa;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    @Test
    void deveCalcularExpressaoComFormula() {
        Funcionario funcionario = new Funcionario();
        funcionario.setHorasTrabalhadas(160.0);
        funcionario.setBonus(300.0);

        assertEquals(8300.0, funcionario.calcularSalario());
    }

}