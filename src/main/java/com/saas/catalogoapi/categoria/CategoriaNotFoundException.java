package com.saas.catalogoapi.categoria;

/**
 * Exceção lançada quando uma categoria não é encontrada pelo ID informado.
 * Estende RuntimeException para não precisar de try/catch obrigatório.
 */
public class CategoriaNotFoundException extends RuntimeException {

    public CategoriaNotFoundException(Long id) {
        super("Categoria não encontrada com o ID: " + id);
    }
}
