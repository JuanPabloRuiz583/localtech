package br.com.fiap.localtec.demo.entities;


import br.com.fiap.localtec.demo.dtos.AluguelRequestDTO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@ToString
public class Aluguel {
    private Long id;
    private Long idPessoa;
    private Long idVeiculo;
    private String veiculoModelo;
    private String pessoaCpf;
    private String pessoaNome;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private BigDecimal valorTotal;

    public Aluguel(AluguelRequestDTO alugueldto, BigDecimal valorTotal) {
        this.idPessoa = alugueldto.idPessoa();
        this.idVeiculo = alugueldto.idVeiculo();
        this.dataInicio = alugueldto.dataInicio();
        this.dataFim = alugueldto.dataFim();
        this.valorTotal = valorTotal;
    }
}
