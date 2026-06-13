package dev.elder.ms_produto.domain.produto.exceptions;

public class EstoqueInsuficienteException extends RuntimeException{
    public EstoqueInsuficienteException(String msg) {
        super(msg);
    }
}
