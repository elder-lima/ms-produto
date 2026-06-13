package dev.elder.ms_produto.service;

import dev.elder.ms_produto.consumer.dtos.Itens;
import dev.elder.ms_produto.consumer.dtos.PedidoCreatedEvent;
import dev.elder.ms_produto.domain.categoria.Categoria;
import dev.elder.ms_produto.domain.produto.Produto;
import dev.elder.ms_produto.domain.produto.dtos.request.ProdutoCreateRequest;
import dev.elder.ms_produto.domain.produto.dtos.response.ProdutoResponse;
import dev.elder.ms_produto.domain.produto.dtos.request.ProdutoUpdateRequest;
import dev.elder.ms_produto.domain.produto.exceptions.ProdutoNotFoundException;
import dev.elder.ms_produto.repository.ProdutoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaService categoriaService;

    public ProdutoService(ProdutoRepository produtoRepository, CategoriaService categoriaService) {
        this.produtoRepository = produtoRepository;
        this.categoriaService = categoriaService;
    }

    @Transactional
    public ProdutoResponse create(ProdutoCreateRequest request) {
        Produto produto = new Produto(
                request.nome(),
                request.descricao(),
                request.preco(),
                request.imageUrl(),
                request.quantidadeEstoque()
        );

        for (UUID categoriaId : request.categorias()) {
            Categoria categoria = categoriaService.findEntityById(categoriaId);
            produto.addCategoria(categoria);
        }

        Produto produtoSalvo = produtoRepository.save(produto);
        return new ProdutoResponse(produtoSalvo);
    }

    @Transactional
    public void baixarEstoque(PedidoCreatedEvent event) {
        for (Itens item : event.itens()) {
            Produto produto = produtoRepository.findById(item.produtoId()).orElseThrow(() -> new ProdutoNotFoundException("Produto não encontrado com id: "+item.produtoId()));
            produto.removerEstoque(item.quantidade());
            produtoRepository.save(produto);
        }
    }

    @Transactional(readOnly = true)
    public ProdutoResponse findById(UUID id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException("Produto não encontrado com id: " + id));
        return new ProdutoResponse(produto);
    }

    @Transactional(readOnly = true)
    public Page<ProdutoResponse> findAll(Pageable pageable) {
        return produtoRepository.findAll(pageable)
                .map(produto -> new ProdutoResponse(produto));
    }

    @Transactional
    public ProdutoResponse update(UUID id, ProdutoUpdateRequest request) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException("Produto não encontrado com id: " + id));

        if (request.nome() != null && !request.nome().isBlank()) {
            produto.setNome(request.nome());
        }
        if (request.descricao() != null && !request.descricao().isBlank()) {
            produto.setDescricao(request.descricao());
        }
        if (request.preco() != null) {
            produto.setPreco(request.preco());
        }
        if (request.imageUrl() != null && !request.imageUrl().isBlank()) {
            produto.setImageUrl(request.imageUrl());
        }
        if (!request.categorias().isEmpty()) {
            for (UUID categoriaId : request.categorias()) {
                Categoria categoria = categoriaService.findEntityById(categoriaId);
                produto.addCategoria(categoria);
            }
        }
        if (request.quantidadeEstoque() != null && request.quantidadeEstoque() > 0) {
            produto.adicionarEstoque(request.quantidadeEstoque());
        }

        Produto produtoAtualizado = produtoRepository.save(produto);
        return new ProdutoResponse(produtoAtualizado);
    }

    @Transactional
    public void delete(UUID id) {
        if (!produtoRepository.existsById(id)) {
            throw new ProdutoNotFoundException("Produto não encontrado com id: " + id);
        }
        produtoRepository.deleteById(id);
    }
}
