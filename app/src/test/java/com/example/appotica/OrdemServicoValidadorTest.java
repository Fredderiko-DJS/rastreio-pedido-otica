package com.example.appotica;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.example.appotica.exception.DadosInvalidosException;
import com.example.appotica.validation.OrdemServicoValidador;

import org.junit.Test;

/**
 * Testes unitários das regras de validação de {@link OrdemServicoValidador},
 * ligados ao requisito RF03.
 */
public class OrdemServicoValidadorTest {

    @Test
    public void rf03_dadosValidosTelefone11Digitos_passa() throws DadosInvalidosException {
        OrdemServicoValidador.validar(
                "Fred Souza",
                "75999998888",
                "Conjunto Armação e Lente",
                "Armação acetato tartaruga + lente antirreflexo",
                450.0
        );
    }

    @Test
    public void rf03_dadosValidosTelefone10DigitosLimiteInferior_passa() throws DadosInvalidosException {
        OrdemServicoValidador.validar(
                "De Jesus",
                "7533334444",
                "Conserto",
                "Solda na haste esquerda e troca de plaquetas",
                45.0
        );
    }

    @Test
    public void rf03_clienteEmBranco_lancaExcecao() {
        DadosInvalidosException ex = assertThrows(
                DadosInvalidosException.class,
                () -> OrdemServicoValidador.validar(
                        "   ",
                        "75999998888",
                        "Conserto",
                        "Troca de parafuso",
                        20.0
                )
        );
        assertEquals("Informe o nome do cliente", ex.getMessage());
    }

    @Test
    public void rf03_telefoneCom9DigitosAbaixoDoLimite_lancaExcecao() {
        DadosInvalidosException ex = assertThrows(
                DadosInvalidosException.class,
                () -> OrdemServicoValidador.validar(
                        "Ana Paula",
                        "759999888",
                        "Conserto",
                        "Alinhamento da armação",
                        30.0
                )
        );
        assertEquals("Telefone deve ter 10 ou 11 números", ex.getMessage());
    }

    @Test
    public void rf03_valorZeroOuNegativo_lancaExcecao() {
        DadosInvalidosException ex = assertThrows(
                DadosInvalidosException.class,
                () -> OrdemServicoValidador.validar(
                        "Carlos Eduardo",
                        "75988887777",
                        "Conjunto Armação e Lente",
                        "Armação metal + lente multifocal",
                        0.0
                )
        );
        assertEquals("Valor deve ser maior que zero", ex.getMessage());
    }
}