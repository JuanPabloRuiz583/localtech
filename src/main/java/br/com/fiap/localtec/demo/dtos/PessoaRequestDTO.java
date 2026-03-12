package br.com.fiap.localtec.demo.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.br.CPF;

public record PessoaRequestDTO(

         Long id,
         @NotNull(message = "O nome da pessoa é obrigatório")
         String nome,
         @NotBlank(message = "O email da pessoa é obrigatório")
         @Email(message = "Email inválido")
         String email,
         @NotBlank(message = "O telefone é obrigatório")
         @Pattern(
                 regexp = "^(\\+55\\s?)?(\\(?\\d{2}\\)?\\s?)?(9?\\d{4})-?\\d{4}$",
                 message = "Telefone inválido"
         )
         String telefone,
         @NotBlank(message = "O CPF é obrigatório")
         @CPF(message = "CPF inválido")
         String cpf
) {
}
