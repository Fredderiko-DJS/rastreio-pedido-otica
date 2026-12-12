package com.example.appotica.validation;

import com.example.appotica.exception.DadosInvalidosException;

public class OrdemServicoValidador {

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
