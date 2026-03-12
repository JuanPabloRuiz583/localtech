package br.com.fiap.localtec.demo.services;

import br.com.fiap.localtec.demo.dtos.PessoaRequestDTO;
import br.com.fiap.localtec.demo.entities.Pessoa;
import br.com.fiap.localtec.demo.entities.Veiculo;
import br.com.fiap.localtec.demo.exceptions.ResourceNotFoundException;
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

    public void save(PessoaRequestDTO dto) {
        Pessoa pessoa = toEntity(dto);
        var save = this.pessoaRepository.save(pessoa);
        Assert.state(save==1, "Erro ao salvar pessoa" + dto.nome());
    }

    public void update(PessoaRequestDTO dto, Long id) {
        Pessoa pessoa = toEntity(dto);
        var update = this.pessoaRepository.update(pessoa, id);
        if(update == 0){
            throw new ResourceNotFoundException("Pessoa não encontrada para atualização: " + id);
        }
    }

    public void deleteById(Long id) {
        var delete = this.pessoaRepository.deleteById(id);
        if(delete == 0){
            throw new ResourceNotFoundException("pessoa não encontrado para exclusão: " + id);
        }
    }


    private Pessoa toEntity(PessoaRequestDTO dto){
        Pessoa pessoa = new Pessoa();
        pessoa.setNome(dto.nome());
        pessoa.setEmail(dto.email());
        pessoa.setCpf(dto.cpf());
        pessoa.setTelefone(dto.telefone());
        return pessoa;
    }
}
