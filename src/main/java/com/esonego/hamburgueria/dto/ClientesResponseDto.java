package com.esonego.hamburgueria.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientesResponseDto {

    private Integer id;
    private String nome;
    private String sobrenome;
    private String email;
    private String telefone;
    private String cep;
    private String rua;
    private Integer numero;
    private String complemento;
}