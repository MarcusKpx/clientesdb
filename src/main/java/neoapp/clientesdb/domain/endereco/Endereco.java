package neoapp.clientesdb.domain.endereco;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Endereco {
    private String cep;
    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String uf;

    public Endereco(DadosEndereco dados) {
        this.cep = dados.cep();
        this.logradouro = dados.logradouro();
        this.numero = dados.numero();
        this.complemento = dados.complemento();
        this.bairro = dados.bairro();
        this.cidade = dados.cidade();
        this.uf = dados.uf();
    }

    public void atualizarInformacoes(DadosEndereco endereco) {
        if (cep != null) {
            this.cep = endereco.cep();
        }
        if (logradouro != null) {
            this.logradouro = endereco.logradouro();
        }
        if (numero != null) {
            this.numero = endereco.numero();
        }
        if (complemento != null) {
            this.complemento = endereco.complemento();
        }
        if (bairro != null) {
            this.bairro = endereco.bairro();
        }
        if (cidade != null) {
            this.cidade = endereco.cidade();
        }
        if (uf != null) {
            this.uf = endereco.uf();
        }
    }
}
