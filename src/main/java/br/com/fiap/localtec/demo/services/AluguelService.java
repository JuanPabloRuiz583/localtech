package br.com.fiap.localtec.demo.services;

import br.com.fiap.localtec.demo.dtos.AluguelRequestDTO;
import br.com.fiap.localtec.demo.entities.Aluguel;
import br.com.fiap.localtec.demo.entities.Pessoa;
import br.com.fiap.localtec.demo.exceptions.ResourceNotFoundException;
import br.com.fiap.localtec.demo.repositories.AluguelRepository;
import br.com.fiap.localtec.demo.repositories.PessoaRepository;
import br.com.fiap.localtec.demo.repositories.VeiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class AluguelService {
    private final AluguelRepository aluguelRepository;
    private final VeiculoRepository veiculoRepository;
    private final PessoaRepository pessoaRepository;

    public AluguelService(AluguelRepository aluguelRepository,VeiculoRepository veiculoRepository,PessoaRepository pessoaRepository) {
        this.aluguelRepository = aluguelRepository;
        this.veiculoRepository = veiculoRepository;
        this.pessoaRepository = pessoaRepository;
    }

    public List<Aluguel> getAll(int page, int size) {
        int offset= (page - 1) * size;
        return this . aluguelRepository.getall(size, offset);
    }

    public Optional<Aluguel> getById(Long id) {
        return Optional.ofNullable(this.aluguelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aluguel não encontrado: " + id)));
    }

    public void save(AluguelRequestDTO aluguel) {
        var aluguelEntity = cacularValorAluguel(aluguel);
        var save = this.aluguelRepository.save(aluguelEntity);
        Assert.state(save==1, "Erro ao salvar aluguel" + aluguel.idPessoa());
    }

    public void update(AluguelRequestDTO aluguel, Long id) {
        var aluguelEntity = cacularValorAluguel(aluguel);
        var update = this.aluguelRepository.update(aluguelEntity, id);
        if(update == 0){
            throw new RuntimeException("Aluguel não encontrada para atualização: " + id);
        }
    }

    public void deleteById(Long id) {
        var delete = this.aluguelRepository.deleteById(id);
        if(delete == 0){
            throw new RuntimeException("aluguel não encontrado para exclusão: " + id);
        }
    }

    public Aluguel cacularValorAluguel(AluguelRequestDTO alugueldto) {
        var pessoa = this.pessoaRepository.findById(alugueldto.idPessoa())
                    .orElseThrow(() -> new ResourceNotFoundException("Pessoa não encontrada: "));
        var veiculo = this.veiculoRepository.findById(alugueldto.idVeiculo())
                .orElseThrow(() -> new ResourceNotFoundException("Veículo não encontrado: "));
        var qtdDias = BigDecimal.valueOf(alugueldto.dataInicio().getDayOfYear() - alugueldto.dataFim().getDayOfYear());
        var valorTotal = veiculo.getValorDiaria().multiply(qtdDias);
        return new Aluguel(alugueldto, valorTotal);
    }
}
