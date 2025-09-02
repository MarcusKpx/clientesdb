package neoapp.clientesdb.domain.cliente;

import neoapp.clientesdb.domain.endereco.Endereco;

public record DadosListagemCliente(Long id, String cpf, String nome, String email, String telefone, String idade, String dataNascimento, Endereco endereco) {
    public DadosListagemCliente(Cliente cliente) {
        this(cliente.getId(), cliente.getCpf(), cliente.getNome(), cliente.getEmail(), cliente.getTelefone(), cliente.getIdade(), cliente.getDataNascimentoFormatada(), cliente.getEndereco());
    }
}
