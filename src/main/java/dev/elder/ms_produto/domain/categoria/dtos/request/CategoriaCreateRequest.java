package dev.elder.ms_produto.domain.categoria.dtos.request;

import jakarta.validation.constraints.NotBlank;

public record CategoriaCreateRequest(
        @NotBlank(message = "Nome da categoria é obrigatório")
        String nome
) {
}

