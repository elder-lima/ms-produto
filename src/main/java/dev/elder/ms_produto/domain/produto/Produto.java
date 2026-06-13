package dev.elder.ms_produto.domain.produto;

import dev.elder.ms_produto.domain.categoria.Categoria;
import dev.elder.ms_produto.domain.produto.exceptions.EstoqueInsuficienteException;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "TB_PRODUTO")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "produto_id")
    private UUID produtoId;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String descricao;

    @Column(nullable = false)
    private BigDecimal preco;

    @Column(nullable = false, name = "image_url")
    private String imageUrl;

    @Column(nullable = false)
    private Integer quantidadeEstoque;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "produto_categoria",
            joinColumns = @JoinColumn(name = "produto_fk"),
            inverseJoinColumns = @JoinColumn(name = "categoria_fk")
    )
    private Set<Categoria> categorias = new HashSet<>();

    public Produto() {
    }

    public Produto(String nome, String descricao, BigDecimal preco, String imageUrl, Integer quantidadeEstoque) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.imageUrl = imageUrl;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void removerEstoque(Integer quantidade) {

        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        if (this.quantidadeEstoque < quantidade) {
            throw new EstoqueInsuficienteException("Estoque Insuficiente.");
        }

        this.quantidadeEstoque -= quantidade;

    }

    public void adicionarEstoque(Integer quantidade) {

        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero");
        }

        this.quantidadeEstoque += quantidade;

    }

    public void addCategoria(Categoria categoria) {
        this.categorias.add(categoria);
        categoria.getProdutos().add(this);
    }

    public UUID getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(UUID produtoId) {
        this.produtoId = produtoId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Set<Categoria> getCategorias() {
        return categorias;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Produto produto = (Produto) o;
        return Objects.equals(produtoId, produto.produtoId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(produtoId);
    }
}
