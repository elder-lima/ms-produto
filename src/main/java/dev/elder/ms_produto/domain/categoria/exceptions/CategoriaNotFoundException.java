package dev.elder.ms_produto.domain.categoria.exceptions;

public class CategoriaNotFoundException extends RuntimeException{
    public CategoriaNotFoundException(String msg) {
        super(msg);
    }
}
