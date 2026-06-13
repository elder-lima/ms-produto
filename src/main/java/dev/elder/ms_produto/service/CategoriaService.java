package dev.elder.ms_produto.service;

import dev.elder.ms_produto.domain.categoria.Categoria;
import dev.elder.ms_produto.domain.categoria.dtos.request.CategoriaCreateRequest;
import dev.elder.ms_produto.domain.categoria.dtos.response.CategoriaResponse;
import dev.elder.ms_produto.domain.categoria.dtos.request.CategoriaUpdateRequest;
import dev.elder.ms_produto.domain.categoria.exceptions.CategoriaAlreadyExistsException;
import dev.elder.ms_produto.domain.categoria.exceptions.CategoriaNotFoundException;
import dev.elder.ms_produto.repository.CategoriaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public CategoriaResponse create(CategoriaCreateRequest request) {
        if (categoriaRepository.existsByNome(request.nome())) {
            throw new CategoriaAlreadyExistsException("Categoria já cadastrada");
        }
        Categoria categoria = new Categoria(request.nome());
        Categoria categoriaSalva = categoriaRepository.save(categoria);
        return new CategoriaResponse(categoriaSalva);
    }

    @Transactional(readOnly = true)
    public CategoriaResponse findById(UUID id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new CategoriaNotFoundException("Categoria não encontrada com id: " + id));
        return new CategoriaResponse(categoria);
    }

    public Categoria findEntityById(UUID id) {
        return categoriaRepository.findById(id).orElseThrow(() -> new CategoriaNotFoundException("Categoria não encontrada com id: " + id));
    }

    @Transactional(readOnly = true)
    public Page<CategoriaResponse> findAll(Pageable pageable) {
        return categoriaRepository.findAll(pageable)
                .map(categoria -> new CategoriaResponse(categoria));
    }

    @Transactional
    public CategoriaResponse update(UUID id, CategoriaUpdateRequest request) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new CategoriaNotFoundException("Categoria não encontrada com id: " + id));

        if (request.nome() != null && !request.nome().isBlank() && !categoriaRepository.existsByNome(request.nome())) {
            categoria.setNome(request.nome());
        }

        Categoria categoriaAtualizada = categoriaRepository.save(categoria);
        return new CategoriaResponse(categoriaAtualizada);
    }

    @Transactional
    public void delete(UUID id) {
        if (!categoriaRepository.existsById(id)) {
            throw new CategoriaNotFoundException("Categoria não encontrada com id: " + id);
        }
        categoriaRepository.deleteById(id);
    }
}
