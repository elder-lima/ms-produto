package dev.elder.ms_produto.domain.categoria.dtos.response;

import dev.elder.ms_produto.domain.categoria.Categoria;

import java.util.UUID;

public record CategoriaResponse(
        UUID categoriaId,
        String nome
) {
    public CategoriaResponse(Categoria categoria) {
        this(
                categoria.getCategoriaId(),
                categoria.getNome()
        );
    }
}

