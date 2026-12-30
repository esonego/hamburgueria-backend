package com.esonego.hamburgueria.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientesRequestDto {

    @NotBlank(message = "Campo nome precisa estar preenchido.")
    private String nome;

    @NotBlank(message = "Campo sobrenome precisa estar preenchido.")
    private String sobrenome;

    @Email(message = "Campo email deve ser válido.")
    @NotBlank(message = "Campo email precisa estar preenchido.")
    private String email;

    @NotBlank(message = "Campo telefone precisa estar preenchido.")
    private String telefone;

    @NotBlank(message = "Campo cep precisa estar preenchido.")
    private String cep;

    @NotBlank(message = "Campo rua precisa estar preenchido.")
    private String rua;

    @NotNull(message = "Campo numero precisa estar preenchido.")
    private Integer numero;

    @NotBlank(message = "Campo complemento precisa estar preenchido.")
    private String complemento;
}