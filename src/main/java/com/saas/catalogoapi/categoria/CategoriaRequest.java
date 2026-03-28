package com.saas.catalogoapi.categoria;

/**
 * DTO de entrada para criação de uma nova categoria.
 * Record é imutável por padrão — ideal para objetos de transferência de dados.
 */
public record CategoriaRequest(
        String nome,
        String descricao
) {}
