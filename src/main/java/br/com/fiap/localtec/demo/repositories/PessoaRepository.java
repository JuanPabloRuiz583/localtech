package br.com.fiap.localtec.demo.repositories;

import br.com.fiap.localtec.demo.entities.Pessoa;

import java.util.List;
import java.util.Optional;

public interface PessoaRepository {
    Optional<Pessoa> findById(Long id);
    List<Pessoa> getall(int size, int offset);
    Integer save(Pessoa pessoa);
    Integer update(Pessoa pessoa, Long id);
    Integer deleteById(Long id);
}
