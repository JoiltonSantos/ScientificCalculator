package infnet.joilton.DR3TP1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
QUESTÃO 9 — Priorizando testes com base na cobertura e comportamento.

Métodos que merecem mais atenção:
- divide(), squareRoot() e log() — possuem validações e lançam exceções,
  exigindo testes tanto do caminho feliz quanto dos corner cases.
- sin() e cos() — envolvem conversão de graus para radianos, sujeitos
  a erros de arredondamento em ponto flutuante.
- add(), subtract(), multiply() e power() — menor risco por não terem
  validação, mas ainda precisam de testes básicos.

Como a cobertura ajuda:
A cobertura mostra quais linhas os testes cobrem.
No IntelliJ, "Run with Coverage" destaca em verde (coberto) e vermelho
(descoberto), facilitando encontrar essas lacunas.
*/

// QUESTÃO 11 — Testes organizados por comportamento.
public class ScientificCalculatorTest {

    /*
    QUESTÃO 4 — Test Fixture com @BeforeEach
    O objeto é instanciado antes de cada teste, garantindo
    isolamento total entre os métodos de teste.
    O mesmo atributo 'calculator' é reaproveitado em todos os testes
    abaixo, mas cada teste recebe uma instância nova devido ao @BeforeEach.
    */
    private ScientificCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ScientificCalculator();
    }

    // --- Operações aritméticas básicas ---

    /*
    QUESTÃO 2 — Primeiro teste: verifica a soma de dois números.

    O que aparece no painel de execução?
    Uma barra verde e o teste marcado com ✓ (check verde) e status PASSED.

    Significado dos ícones e mensagens:
    ✓ (check verde) — o teste passou, todas as asserções foram satisfeitas.
    Tempo (ex: 15ms) — duração do teste.
    Se falhasse, apareceria ✗ com a mensagem de erro.
    */
    @Test
    void deveSomarDoisNumerosCorretamente() {
        // Arrange
        double a = 5.0;
        double b = 3.0;

        // Act
        double resultado = calculator.add(a, b);

        // Assert
        assertEquals(8.0, resultado, "5.0 + 3.0 deve ser igual a 8.0");
    }

    // QUESTÃO 3 — Teste de subtract com as 4 fases explícitas.
    @Test
    void deveSubtrairDoisNumerosCorretamente() {
        // FASE 1: SETUP (Arrange)
        // O objeto 'calculator' já foi criado pelo @BeforeEach.
        double a = 10.0;
        double b = 4.0;

        // FASE 2: EXECUTION (Act)
        double resultado = calculator.subtract(a, b);

        // FASE 3: ASSERTION (Assert)
        assertEquals(6.0, resultado, "10.0 - 4.0 deve ser igual a 6.0");

        // FASE 4: TEARDOWN
        // Não é necessário neste caso, pois não há recursos externos
        // (arquivos, conexões, etc.) a serem liberados.
    }

    // --- Operações matemáticas avançadas ---

    // QUESTÃO 5 — Happy Path: raiz quadrada de número positivo.
    @Test
    void deveCalcularRaizQuadradaDeNumeroPositivo() {
        double resultado = calculator.squareRoot(25.0);
        assertEquals(5.0, resultado, "√25 deve ser igual a 5.0");
    }

    // QUESTÃO 8 — Teste do metodo log para valor positivo.
    @Test
    void deveCalcularLogaritmoNaturalDeValorPositivo() {
        // ln(e) = 1.0
        double resultado = calculator.log(Math.E);
        assertEquals(1.0, resultado, 1e-10, "ln(e) deve ser igual a 1.0");
    }

    // --- Funções trigonométricas ---

    // QUESTÃO 8 — Teste do metodo sin para ângulos conhecidos.
    @Test
    void deveCalcularSenoDeAngulosConhecidos() {
        assertEquals(0.0, calculator.sin(0), 1e-10, "sin(0°) deve ser 0");
        assertEquals(0.5, calculator.sin(30), 1e-10, "sin(30°) deve ser 0.5");
        assertEquals(1.0, calculator.sin(90), 1e-10, "sin(90°) deve ser 1");
    }

    // --- Cenários de exceção / corner cases ---

    // QUESTÃO 6 — Corner Case: raiz quadrada de número negativo.
    @Test
    void deveLancarExcecaoParaRaizQuadradaDeNumeroNegativo() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.squareRoot(-4.0),
                "Raiz de número negativo deve lançar IllegalArgumentException"
        );
        assertEquals("Negative number", exception.getMessage());
    }

    // QUESTÃO 7 — Divisão por zero deve lançar exceção.
    @Test
    void deveLancarExcecaoAoDividirPorZero() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10.0, 0.0),
                "Divisão por zero deve lançar IllegalArgumentException"
        );
        assertEquals("Division by zero", exception.getMessage());
    }

    /*
    QUESTÃO 10 — Revisão dos nomes dos testes.
    Padrão adotado: "deve + ação + condição/contexto".

    Exemplo 1: "testAddition" → "deveSomarDoisNumerosCorretamente"
    O original só repete o nome do metodo. O novo nome explicita o que
    deve acontecer (somar), com qual entrada e a expectativa
    (corretamente). O relatório de testes fica legível sem abrir o código.

    Exemplo 2: "testSquareRootNegative" → "deveLancarExcecaoParaRaizQuadradaDeNumeroNegativo"
    O original é ambíguo — não diz se esperamos NaN, um valor ou exceção.
    O novo nome deixa claro que o comportamento correto é lançar exceção,
    informação essencial em corner cases onde o resultado não é um valor
    de retorno, mas uma falha controlada.
    */
}