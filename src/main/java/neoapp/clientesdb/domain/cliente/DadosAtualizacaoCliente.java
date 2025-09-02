package neoapp.clientesdb.domain.cliente;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import neoapp.clientesdb.domain.endereco.DadosEndereco;

public record DadosAtualizacaoCliente(
        String nome,
        @Email
        String email,
        @Pattern(regexp = "^[0-9]{11}$", message = "Número do telefone deve conter 11 dígitos.")
        String telefone,
        @Valid
        DadosEndereco endereco
) {
}
