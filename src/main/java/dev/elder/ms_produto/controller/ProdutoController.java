package dev.elder.ms_produto.controller;

import dev.elder.ms_produto.domain.produto.dtos.request.ProdutoCreateRequest;
import dev.elder.ms_produto.domain.produto.dtos.response.ProdutoResponse;
import dev.elder.ms_produto.domain.produto.dtos.request.ProdutoUpdateRequest;
import dev.elder.ms_produto.service.ProdutoService;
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
@RequestMapping("/produtos")
public class ProdutoController {

	private final ProdutoService produtoService;

	public ProdutoController(ProdutoService produtoService) {
		this.produtoService = produtoService;
	}

	@PostMapping
	@PreAuthorize("hasAuthority('SCOPE_ADMIN')")
	public ResponseEntity<ProdutoResponse> create(
			@Valid @RequestBody ProdutoCreateRequest request,
			UriComponentsBuilder uriBuilder) {
		ProdutoResponse response = produtoService.create(request);
		URI location = uriBuilder.path("/produtos/{id}")
				.buildAndExpand(response.produtoId())
				.toUri();
		return ResponseEntity.created(location).body(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ProdutoResponse> findById(@PathVariable UUID id) {
		ProdutoResponse response = produtoService.findById(id);
		return ResponseEntity.ok(response);
	}

	@GetMapping
	public ResponseEntity<Page<ProdutoResponse>> findAll(Pageable pageable) {
		Page<ProdutoResponse> page = produtoService.findAll(pageable);
		return ResponseEntity.ok(page);
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasAuthority('SCOPE_ADMIN')")
	public ResponseEntity<ProdutoResponse> update(
			@PathVariable UUID id,
			@Valid @RequestBody ProdutoUpdateRequest request) {
		ProdutoResponse response = produtoService.update(id, request);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasAuthority('SCOPE_ADMIN')")
	public ResponseEntity<Void> delete(@PathVariable UUID id) {
		produtoService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
