package com.saas.catalogoapi.categoria;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST que expõe os endpoints da API de categorias.
 *
 * @RestController = @Controller + @ResponseBody (retorna JSON automaticamente)
 * @RequestMapping define o caminho base para todos os endpoints desta classe.
 * @Tag adiciona uma descrição no Swagger UI.
 */
@RestController
@RequestMapping("/api/v1/categorias")
@Tag(name = "Categorias", description = "Endpoints para gerenciamento de categorias do catálogo")
public class CategoriaController {

    // Injeção de dependência via construtor (boa prática recomendada pelo Spring)
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    /**
     * GET /api/v1/categorias
     * Retorna a lista completa de categorias.
     */
    @GetMapping
    @Operation(summary = "Listar todas as categorias", description = "Retorna a lista completa de categorias cadastradas")
    public ResponseEntity<List<CategoriaResponse>> listarTodas() {
        return ResponseEntity.ok(categoriaService.listarTodas());
    }

    /**
     * GET /api/v1/categorias/{id}
     * Retorna uma categoria específica pelo ID.
     * Se não encontrar, o GlobalExceptionHandler retorna 404.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar categoria por ID", description = "Retorna uma única categoria pelo seu identificador")
    public ResponseEntity<CategoriaResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(categoriaService.buscarPorId(id));
    }

    /**
     * POST /api/v1/categorias
     * Cria uma nova categoria e retorna HTTP 201 (Created).
     */
    @PostMapping
    @Operation(summary = "Criar nova categoria", description = "Cadastra uma nova categoria no catálogo")
    public ResponseEntity<CategoriaResponse> criar(@RequestBody CategoriaRequest request) {
        CategoriaResponse criada = categoriaService.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }
}
