package dev.elder.ms_produto.controller;

import dev.elder.ms_produto.domain.categoria.dtos.request.CategoriaCreateRequest;
import dev.elder.ms_produto.domain.categoria.dtos.response.CategoriaResponse;
import dev.elder.ms_produto.domain.categoria.dtos.request.CategoriaUpdateRequest;
import dev.elder.ms_produto.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

	private final CategoriaService categoriaService;

	public CategoriaController(CategoriaService categoriaService) {
		this.categoriaService = categoriaService;
	}

	@PostMapping
	@PreAuthorize("hasAuthority('SCOPE_ADMIN')")
	public ResponseEntity<CategoriaResponse> create(
			@Valid @RequestBody CategoriaCreateRequest request,
			UriComponentsBuilder uriBuilder) {
		CategoriaResponse response = categoriaService.create(request);
		URI location = uriBuilder.path("/categorias/{id}")
				.buildAndExpand(response.categoriaId())
				.toUri();
		return ResponseEntity.created(location).body(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<CategoriaResponse> findById(@PathVariable UUID id) {
		CategoriaResponse response = categoriaService.findById(id);
		return ResponseEntity.ok(response);
	}

	@GetMapping
	public ResponseEntity<Page<CategoriaResponse>> findAll(Pageable pageable) {
		Page<CategoriaResponse> page = categoriaService.findAll(pageable);
		return ResponseEntity.ok(page);
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasAuthority('SCOPE_ADMIN')")
	public ResponseEntity<CategoriaResponse> update(
			@PathVariable UUID id,
			@Valid @RequestBody CategoriaUpdateRequest request) {
		CategoriaResponse response = categoriaService.update(id, request);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasAuthority('SCOPE_ADMIN')")
	public ResponseEntity<Void> delete(@PathVariable UUID id) {
		categoriaService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
