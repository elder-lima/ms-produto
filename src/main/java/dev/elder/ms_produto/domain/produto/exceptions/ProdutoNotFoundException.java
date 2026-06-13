package dev.elder.ms_produto.domain.produto.exceptions;

public class ProdutoNotFoundException extends RuntimeException{
    public ProdutoNotFoundException(String msg) {
        super(msg);
    }
}
