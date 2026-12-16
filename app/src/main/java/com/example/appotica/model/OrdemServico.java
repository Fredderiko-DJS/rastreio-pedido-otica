package com.example.appotica.model;

/**
 * Representa uma ordem de serviço (OS) de uma ótica, como conserto
 * ou venda de conjunto de armação e lente.
 */
public class OrdemServico {
    private final int id;
    private final String cliente;
    private final String telefone;
    private final String tipoServico;
    private final String descricao;
    private final double valor;


    /**
     * Cria o o que uma ordem de seviço possui e define os parametros de OrdemServico.
     * @param id identificador da Ordem de servoço(OS)
     * @param cliente nome do cliente
     * @param telefone telefone do cliente
     * @param tipoServiço o tipo do seviço (EX: conserto, conjunto armaçao e lente ou somente lente)
     * @param descricao detalha o conserto que sera feito na armação ou na lente
     * @param valor valor total do serviço em reais
     */
    public OrdemServico(int id, String cliente, String telefone, String tipoServiço, String descricao, double valor) {
        this.id = id;
        this.cliente = cliente;
        this.telefone = telefone;
        this.tipoServico = tipoServiço;
        this.descricao = descricao;
        this.valor = valor;
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getTipoServico() {
        return tipoServico;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }
}
