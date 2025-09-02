package neoapp.clientesdb.domain.cliente;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Page<Cliente> findAllByAtivoTrue(Pageable paginacao);

    boolean existsByCpfAndAtivoTrue(String cpf);

    boolean existsByEmailAndAtivoTrue(String email);

    Page<Cliente> findAllByNomeContainingIgnoreCaseAndAtivoTrue(String nome, Pageable paginacao);

    Page<Cliente> findAllByEmailContainingIgnoreCaseAndAtivoTrue(String email, Pageable paginacao);

    Page<Cliente> findAllByEnderecoCidadeContainingIgnoreCaseAndAtivoTrue(String cidade, Pageable paginacao);

    Page<Cliente> findAllByEnderecoUfContainingIgnoreCaseAndAtivoTrue(String uf, Pageable paginacao);

    Page<Cliente> getReferenceByCpfAndAtivoTrue(String cpf, Pageable paginacao);

    Page<Cliente> getReferenceByIdAndAtivoTrue(Long id, Pageable paginacao);

    @Query(value = "SELECT * FROM clientes WHERE " +
            "STR_TO_DATE(CONCAT(anoNascimento, '-', mesNascimento, '-', diaNascimento), '%Y-%c-%e') " +
            "BETWEEN :dataInicio AND :dataFim",
            nativeQuery = true)
    Page<Cliente> findByDataNascimentoBetween(
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim,
            Pageable paginacao);
}
