package neoapp.clientesdb.domain.cliente;

import neoapp.clientesdb.domain.ValidacaoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class Validador {
    @Autowired
    private ClienteRepository repository;

    public void cpf(String cpf) {
        if (repository.existsByCpfAndAtivoTrue(cpf)) {
            throw new ValidacaoException("CPF já cadastrado.");
        }

        if (cpf.equals("00000000000") || cpf.equals("11111111111") || cpf.equals("22222222222") ||
                cpf.equals("33333333333") || cpf.equals("44444444444") || cpf.equals("55555555555")
                || cpf.equals("66666666666") || cpf.equals("77777777777") || cpf.equals("88888888888")
                || cpf.equals("99999999999")) {
            throw new ValidacaoException("CPF inválido.");
        }
        char dig10, dig11;
        int sm, i, r, num, peso;

        try {
            sm = 0; peso = 10; for (i=0; i<9; i++) {
                num = (cpf.charAt(i) - 48);
                sm = sm + (num * peso);
                peso = peso - 1;
            }
            r = 11 - (sm % 11);

            if ((r == 10) || (r == 11)) {
                dig10 = '0';
            } else {
                dig10 = (char)(r + 48);
            }
            sm = 0;
            peso = 11;
            for(i=0; i<10; i++) {
                num = (cpf.charAt(i) - 48);
                sm = sm + (num * peso);
                peso = peso - 1;
            }

            r = 11 - (sm % 11);

            if ((r == 10) || (r == 11)) {
                dig11 = '0';
            } else {
                dig11 = (char)(r + 48);
            }
            if ((r == 10) || (r == 11)) {
                dig11 = '0';
            } else {
                dig11 = (char)(r + 48);
            }
            if ((dig10 != cpf.charAt(9)) || (dig11 != cpf.charAt(10))) {
                throw new ValidacaoException("CPF inválido.");
            }
        } catch (Exception e) {
            throw new ValidacaoException("CPF inválido.");
        }

    }

    public void email(String email) {
        if (repository.existsByEmailAndAtivoTrue(email)) {
            throw new ValidacaoException("Email já cadastrado.");
        }
    }

    public void dataNascimento(String diaNascimento, String mesNascimento, String anoNascimento){
        try {
            LocalDate dataNascimento = LocalDate.of(Integer.parseInt(anoNascimento), Integer.parseInt(mesNascimento), Integer.parseInt(diaNascimento));
            if (dataNascimento.isAfter(LocalDate.now())) {
                throw new ValidacaoException("Data de nascimento deve ser válida.");
            }
        } catch (Exception e) {
            throw new ValidacaoException("Data de nascimento deve ser válida.");
        }
    }
}
