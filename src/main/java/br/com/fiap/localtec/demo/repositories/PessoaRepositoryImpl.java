package br.com.fiap.localtec.demo.repositories;

import br.com.fiap.localtec.demo.entities.Pessoa;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PessoaRepositoryImpl implements PessoaRepository{


    private final JdbcClient jdbcClient;

    public PessoaRepositoryImpl (JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<Pessoa> findById(Long id) {
        return this.jdbcClient
                .sql("SELECT * FROM pessoas WHERE id = :id")
                .param("id", id)
                .query(Pessoa.class)
                .optional();
    }

    @Override
    public List<Pessoa> getall(int size, int offset) {
        return this.jdbcClient
                .sql("SELECT * FROM pessoas LIMIT :size OFFSET :offset")
                .param("size", size)
                .param("offset", offset)
                .query(Pessoa.class)
                .list();
    }

    @Override
    public Integer save(Pessoa pessoa) {
        return this .jdbcClient
                .sql("INSERT INTO pessoas (nome, email, cpf, telefone) VALUES (:nome, :email, :cpf, :telefone)")
                .param("nome", pessoa.getNome())
                .param("email", pessoa.getEmail())
                .param("cpf", pessoa.getCpf())
                .param("telefone", pessoa.getTelefone())
                .update();
    }

    @Override
    public Integer update(Pessoa pessoa, Long id) {
        return this.jdbcClient
                .sql("UPDATE pessoas SET nome = :nome, email = :email, cpf = :cpf, telefone = :telefone WHERE id = :id")
                .param("nome", pessoa.getNome())
                .param("email", pessoa.getEmail())
                .param("cpf", pessoa.getCpf())
                .param("telefone", pessoa.getTelefone())
                .param("id", id)
                .update();
    }

    @Override
    public Integer deleteById(Long id) {
        return this.jdbcClient
                .sql("DELETE FROM pessoas WHERE id = :id")
                .param("id", id)
                .update();
    }
}
