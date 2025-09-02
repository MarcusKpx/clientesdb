package neoapp.clientesdb.domain.endereco;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record DadosEndereco (
        @NotNull @Pattern(regexp = "^[0-9]{8}$", message = "CEP deve conter 8 dígitos.")
        String cep,
        @NotBlank
        String logradouro,
        @Pattern(regexp = "^[0-9]*$", message = "Número deve conter apenas dígitos.")
        String numero,
        String complemento,
        @NotBlank
        String bairro,
        @NotBlank
        String cidade,
        @NotBlank @Pattern(regexp = "^(AC|AL|AP|AM|BA|CE|DF|ES|GO|MA|MT|MS|MG|PA|PB|PR|PE|PI|RJ|RN|RS|RO|RR|SC|SP|SE|TO)$",
                message = "UF deve ser uma sigla válida de estado brasileiro (Apenas maiúsculo).")
        String uf) {
}