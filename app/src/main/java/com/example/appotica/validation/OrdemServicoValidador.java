package com.example.appotica.validation;

import com.example.appotica.exception.DadosInvalidosException;

/**
 * Valida os dados de uma ordem de serviço antes de salvar ou atualizar no banco.
 */
public class OrdemServicoValidador {

    /**
     * Confere os campos obrigatórios e as regras de formato de uma ordem de serviço.
     *
     * @param cliente nome do cliente, obrigatório e não vazio
     * @param telefone telefone com 10 ou 11 dígitos numéricos
     * @param tipoServico tipo do serviço (ex.: Conserto ou Conjunto Armação e Lente)
     * @param descricao descrição do serviço ou conjunto de armação e lente
     * @param valor valor do serviço, deve ser maior que zero
     * @throws DadosInvalidosException se algum campo for inválido
     */
    public  static void validar(String cliente, String telefone, String tipoServico,
                                String descricao, double valor) throws DadosInvalidosException {
        if (cliente == null || cliente.trim().isEmpty()){
            throw  new DadosInvalidosException("Informe o  nome do cliente ");
        }
        if (telefone == null || !telefone.trim().matches("\\d{10,11}")){
            throw new DadosInvalidosException("Telefone invalido (deve ter 10 ou 11 caracteres)");
        }
        if (tipoServico == null || tipoServico.trim().isEmpty()){
            throw  new DadosInvalidosException("Selecione ou informe um tipo de serviço ");
        }
        if (descricao == null || descricao.trim().isEmpty()){
            throw  new DadosInvalidosException("Informea descriçao do servoço");
        }
        if (Double.isNaN(valor)|| Double.isInfinite(valor)|| valor <= 0){
            throw new DadosInvalidosException("Valor deve ser maior que zero");
        }

    }
}
