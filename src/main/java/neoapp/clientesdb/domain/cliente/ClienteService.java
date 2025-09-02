package neoapp.clientesdb.domain.cliente;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository repository;

    @Autowired
    private Validador validar;

    public Cliente cadastrar(@Valid DadosCadastroCliente dados) {
        validar.cpf(dados.cpf());
        validar.email(dados.email());
        validar.dataNascimento(dados.diaNascimento(), dados.mesNascimento(), dados.anoNascimento());
        var cliente = new Cliente(dados);
        repository.save(cliente);
        return cliente;
    }

    public DadosListagemCliente atualizar(Long id, @Valid DadosAtualizacaoCliente dados) {
        validar.email(dados.email());
        var cliente = repository.getReferenceById(id);
        cliente.atualizarInformacoes(dados);
        return new DadosListagemCliente(cliente);
    }

    public Page<DadosListagemCliente> listar(Long id, String nome, String cpf, String email, Integer idade, String cidade, String uf, Pageable paginacao) {
        if ( id!= null) {
            return repository.getReferenceByIdAndAtivoTrue(id, paginacao).map(DadosListagemCliente::new);
        } else if (cpf != null) {
            return repository.getReferenceByCpfAndAtivoTrue(cpf, paginacao).map(DadosListagemCliente::new);
        } else if (nome != null) {
            return repository.findAllByNomeContainingIgnoreCaseAndAtivoTrue(nome, paginacao).map(DadosListagemCliente::new);
        } else if (email != null) {
            return repository.findAllByEmailContainingIgnoreCaseAndAtivoTrue(email, paginacao).map(DadosListagemCliente::new);
        } else if (idade != null) {
            LocalDate dataFim = LocalDate.now().minusYears(idade);
            LocalDate dataInicio = LocalDate.now().minusYears(idade + 1).plusDays(1);
            return repository.findByDataNascimentoBetween(dataInicio, dataFim, paginacao).map(DadosListagemCliente::new);
        } else if (cidade != null) {
            return repository.findAllByEnderecoCidadeContainingIgnoreCaseAndAtivoTrue(cidade, paginacao).map(DadosListagemCliente::new);
        } else if (uf != null) {
            return repository.findAllByEnderecoUfContainingIgnoreCaseAndAtivoTrue(uf, paginacao).map(DadosListagemCliente::new);
        } else {
            return repository.findAllByAtivoTrue(paginacao).map(DadosListagemCliente::new);
        }
    }
}
