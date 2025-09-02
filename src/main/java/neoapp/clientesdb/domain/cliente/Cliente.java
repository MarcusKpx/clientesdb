package neoapp.clientesdb.domain.cliente;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import neoapp.clientesdb.domain.endereco.Endereco;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

@Table(name = "clientes")
@Entity(name = "Cliente")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Cliente {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cpf;
    private String nome;
    private String email;
    private String telefone;
    @Embedded
    private Endereco endereco;
    private String diaNascimento;
    private String mesNascimento;
    private String anoNascimento;
    private Boolean ativo;

    public String getDataNascimentoFormatada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return LocalDate.of(Integer.parseInt(anoNascimento), Integer.parseInt(mesNascimento), Integer.parseInt(diaNascimento)).format(formatter);
    }

    public String getIdade() {
        int idade = Period.between(LocalDate.of(Integer.parseInt(anoNascimento), Integer.parseInt(mesNascimento), Integer.parseInt(diaNascimento)), LocalDate.now()).getYears();
        return idade + " anos";
    }

    public Cliente(DadosCadastroCliente dados) {
        this.cpf = dados.cpf();
        this.nome = dados.nome();
        this.email = dados.email();
        this.telefone = dados.telefone();
        this.diaNascimento = dados.diaNascimento();
        this.mesNascimento = dados.mesNascimento();
        this.anoNascimento = dados.anoNascimento();
        this.endereco = new Endereco(dados.endereco());
        this.ativo = true;
    }

    public void atualizarInformacoes(DadosAtualizacaoCliente dados) {
        if (dados.nome() != null) {
            this.nome = dados.nome();
        }
        if (dados.email() != null){
            this.email = dados.email();
        }
        if (dados.telefone() != null) {
            this.telefone = dados.telefone();
        }
        if (dados.endereco() != null) {
            this.endereco.atualizarInformacoes(dados.endereco());
        }
    }

    public void excluir() {
        this.ativo = false;
    }

    public Long getId() {
        return id;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public String getDiaNascimento() {
        return diaNascimento;
    }

    public String getMesNascimento() {
        return mesNascimento;
    }

    public String getAnoNascimento() {
        return anoNascimento;
    }

    public Boolean getAtivo() {
        return ativo;
    }
}
