package br.com.fiap.localtec.demo.dtos;

import java.time.LocalDate;

public record AluguelRequestDTO (
        Long idPessoa,
        Long idVeiculo,
        LocalDate dataInicio,
        LocalDate dataFim
) {
}
