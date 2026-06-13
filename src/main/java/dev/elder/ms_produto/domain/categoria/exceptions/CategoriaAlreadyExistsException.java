package dev.elder.ms_produto.domain.categoria.exceptions;

public class CategoriaAlreadyExistsException extends RuntimeException{
    public CategoriaAlreadyExistsException(String msg) {
        super(msg);
    }
}
