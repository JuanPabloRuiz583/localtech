package br.com.fiap.localtec.demo.dtos;

import java.util.List;

public record ValidationErrorDTO(List<String> errors , int status) {
}
