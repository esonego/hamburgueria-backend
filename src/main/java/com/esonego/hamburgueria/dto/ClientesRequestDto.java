package com.esonego.hamburgueria.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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

    @Pattern(regexp = "[0-9]{5}-?[0-9]{3}", message = "Campo cep deve conter 8 dígitos.")
    @NotBlank(message = "Campo cep precisa estar preenchido.")
    private String cep;

    @NotBlank(message = "Campo rua precisa estar preenchido.")
    private String rua;

    @NotNull(message = "Campo numero precisa estar preenchido.")
    private Integer numero;

    private String complemento;
}