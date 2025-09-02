package neoapp.clientesdb.domain.cliente;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import neoapp.clientesdb.domain.endereco.DadosEndereco;

public record DadosCadastroCliente(
        @NotNull @Pattern(regexp = "^[0-9]{11}$", message = "CPF deve conter 11 dígitos.")
        String cpf,
        @NotBlank
        String nome,
        @NotBlank @Email
        String email,
        @NotNull @Pattern(regexp = "^[0-9]{11}$", message = "Número do telefone deve conter 11 dígitos.")
        String telefone,
        @NotNull @Pattern(regexp = "^(0[1-9]|[12][0-9]|3[01])$", message = "Dia deve ser entre 01 e 31.")
        String diaNascimento,
        @NotNull @Pattern(regexp = "^(0[1-9]|1[0-2])$", message = "Mês deve ser entre 01 e 12.")
        String mesNascimento,
        @NotNull @Pattern(regexp = "^[0-9]{4}$", message = "Digite o ano com 4 dígitos.")
        String anoNascimento,
        @NotNull @Valid
        DadosEndereco endereco
) { }
