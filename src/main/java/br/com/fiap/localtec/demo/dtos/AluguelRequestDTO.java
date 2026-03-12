package br.com.fiap.localtec.demo.dtos;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


public record AluguelRequestDTO (
        @NotNull(message = "O id da pessoa é obrigatório")
        Long idPessoa,
        @NotNull(message = "O id do veiculo é obrigatório")
        Long idVeiculo,

        @FutureOrPresent(message = "A data deve ser hoje ou futura")
        LocalDate dataInicio,

        @Future(message = "A data deve ser futura")
        LocalDate dataFim
) {
}
