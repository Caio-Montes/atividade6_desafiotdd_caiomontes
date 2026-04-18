package com.caixa;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CaixaEletronicoTest {

    @Test
    void deve_retornar_3_notas_100_1_nota_50_1_nota_20_1_nota_10_para_380() {

        // Arrange (Preparar)
        ImpressoraResultado impressora = mock(ImpressoraResultado.class);
        CaixaEletronico caixa = new CaixaEletronico(impressora);

        // Act (Agir)
        ResultadoSaque resultado = caixa.sacar(380);

        // Assert (Verificar)
        assertEquals(3, resultado.getNotas100());
        assertEquals(1, resultado.getNotas50());
        assertEquals(1, resultado.getNotas20());
        assertEquals(1, resultado.getNotas10());

        verify(impressora, times(1)).imprimir(resultado);
    }

    @Test
    void deve_retornar_1_nota_20_1_nota_10_para_30() {

        // Arrange
        ImpressoraResultado impressora = mock(ImpressoraResultado.class);
        CaixaEletronico caixa = new CaixaEletronico(impressora);

        // Act
        ResultadoSaque resultado = caixa.sacar(30);

        // Assert
        assertEquals(0, resultado.getNotas100());
        assertEquals(0, resultado.getNotas50());
        assertEquals(1, resultado.getNotas20());
        assertEquals(1, resultado.getNotas10());

        verify(impressora, times(1)).imprimir(resultado);
    }

    @Test
    void deve_lancar_excecao_para_valor_35() {

        // Arrange
        ImpressoraResultado impressora = mock(ImpressoraResultado.class);
        CaixaEletronico caixa = new CaixaEletronico(impressora);

        // Act + Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> caixa.sacar(35));

        assertEquals("Valor inválido", ex.getMessage());

        verify(impressora, never()).imprimir(any());
    }

    @Test
    void deve_lancar_excecao_para_valor_zero() {

        // Arrange
        CaixaEletronico caixa = new CaixaEletronico(null);

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> caixa.sacar(0));
    }

    @Test
    void deve_lancar_excecao_para_valor_negativo() {

        // Arrange
        CaixaEletronico caixa = new CaixaEletronico(null);

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> caixa.sacar(-10));
    }
    @Test
    void deve_retornar_1_nota_100_1_nota_10_para_110_sem_imprimir_se_impressora_for_null() {
        // Arrange (Testando o Edge Case de máquina sem impressora)
        CaixaEletronico caixa = new CaixaEletronico(null);

        // Act
        ResultadoSaque resultado = caixa.sacar(110);

        // Assert
        assertEquals(1, resultado.getNotas100());
        assertEquals(0, resultado.getNotas50());
        assertEquals(0, resultado.getNotas20());
        assertEquals(1, resultado.getNotas10());
        // Não usamos verify() aqui porque a impressora é null, provando que o código não dá erro (NullPointerException).
    }

    @Test
    void deve_retornar_1_nota_100_1_nota_20_para_120() {
        // Arrange (Testando mais um Happy Path intermediário)
        ImpressoraResultado impressora = mock(ImpressoraResultado.class);
        CaixaEletronico caixa = new CaixaEletronico(impressora);

        // Act
        ResultadoSaque resultado = caixa.sacar(120);

        // Assert
        assertEquals(1, resultado.getNotas100());
        assertEquals(0, resultado.getNotas50());
        assertEquals(1, resultado.getNotas20());
        assertEquals(0, resultado.getNotas10());
        
        verify(impressora, times(1)).imprimir(resultado);
    }
}