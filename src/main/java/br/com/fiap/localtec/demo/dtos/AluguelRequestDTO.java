package br.com.fiap.localtec.demo.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

public record AluguelRequestDTO (
        @NotNull(message = "O id da pessoa é obrigatório")
        Long idPessoa,
        @NotNull(message = "O id do veiculo é obrigatório")
        Long idVeiculo,
        LocalDate dataInicio,
        LocalDate dataFim
) {
}
