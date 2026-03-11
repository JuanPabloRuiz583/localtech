package br.com.fiap.localtec.demo.services;

import br.com.fiap.localtec.demo.entities.Pessoa;
import br.com.fiap.localtec.demo.entities.Veiculo;
import br.com.fiap.localtec.demo.repositories.PessoaRepository;
import br.com.fiap.localtec.demo.repositories.VeiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.List;
import java.util.Optional;

@Service
public class PessoaService {
    private final PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }

    public List<Pessoa> getAll(int page, int size) {
        int offset= (page - 1) * size;
        return this . pessoaRepository.getall(size, offset);
    }

    public Optional<Pessoa> getById(Long id) {
        return this.pessoaRepository.findById(id);
    }

    public void save(Pessoa pessoa) {
        var save = this.pessoaRepository.save(pessoa);
        Assert.state(save==1, "Erro ao salvar pessoa" + pessoa.getNome());
    }

    public void update(Pessoa pessoa, Long id) {
        var update = this.pessoaRepository.update(pessoa, id);
        if(update == 0){
            throw new RuntimeException("Pessoa não encontrada para atualização: " + id);
        }
    }

    public void deleteById(Long id) {
        var delete = this.pessoaRepository.deleteById(id);
        if(delete == 0){
            throw new RuntimeException("pessoa não encontrado para exclusão: " + id);
        }
    }
}
