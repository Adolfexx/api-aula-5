package com.saas.catalogoapi.categoria;

/**
 * DTO de saída com os dados de uma categoria retornada pela API.
 */
public record CategoriaResponse(
        Long id,
        String nome,
        String descricao
) {}
