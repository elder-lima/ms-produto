package dev.elder.ms_produto.controller.exceptions;

import dev.elder.ms_produto.domain.categoria.exceptions.CategoriaAlreadyExistsException;
import dev.elder.ms_produto.domain.categoria.exceptions.CategoriaNotFoundException;
import dev.elder.ms_produto.domain.produto.exceptions.EstoqueInsuficienteException;
import dev.elder.ms_produto.domain.produto.exceptions.ProdutoNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class TratadorGlobalException {

    @ExceptionHandler(ProdutoNotFoundException.class)
    public ResponseEntity<ErroApi> produtoNotFoundException(ProdutoNotFoundException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErroApi(
                        Instant.now(),
                        404,
                        "Produto não Encontrado",
                        ex.getMessage(),
                        request.getRequestURI(),
                        List.of()
                )
        );
    }

    @ExceptionHandler(EstoqueInsuficienteException.class)
    public ResponseEntity<ErroApi> estoqueInsuficienteException(EstoqueInsuficienteException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ErroApi(
                        Instant.now(),
                        409,
                        "Estoque Insuficiente.",
                        ex.getMessage(),
                        request.getRequestURI(),
                        List.of()
                )
        );
    }

    @ExceptionHandler(CategoriaAlreadyExistsException.class)
    public ResponseEntity<ErroApi> categoriaAlreadyExistsException(CategoriaAlreadyExistsException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ErroApi(
                        Instant.now(),
                        409,
                        "Categoria já Existente.",
                        ex.getMessage(),
                        request.getRequestURI(),
                        List.of()
                )
        );
    }

    @ExceptionHandler(CategoriaNotFoundException.class)
    public ResponseEntity<ErroApi> categoriaNotFoundException(CategoriaNotFoundException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErroApi(
                        Instant.now(),
                        404,
                        "Categoria não Encontrada.",
                        ex.getMessage(),
                        request.getRequestURI(),
                        List.of()
                )
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErroApi> illegalArgumentException(IllegalArgumentException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ErroApi(
                        Instant.now(),
                        400,
                        "Argumento Inválido.",
                        ex.getMessage(),
                        request.getRequestURI(),
                        List.of()
                )
        );
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroApi> erroValidacoes(MethodArgumentNotValidException ex, HttpServletRequest request) {

        List<ErroApi.ErroCampo> campos = ex.getBindingResult().getFieldErrors().stream()
                .map(fe -> new ErroApi.ErroCampo(fe.getField(), mensagem(fe)))
                .toList();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ErroApi(
                        Instant.now(),
                        400,
                        "Requisição Inválida.",
                        "Erro de validação.",
                        request.getRequestURI(),
                        campos
                )
        );
    }

    private String mensagem(FieldError fe) {
        return fe.getDefaultMessage() != null ? fe.getDefaultMessage() : "inválido";
    }

}
