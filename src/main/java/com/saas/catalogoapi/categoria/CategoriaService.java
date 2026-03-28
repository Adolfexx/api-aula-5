package com.saas.catalogoapi.categoria;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Camada de serviço com a lógica de negócio para gerenciar categorias.
 * Os dados são armazenados em memória (List) — sem banco de dados.
 *
 * @Service marca esta classe como um bean gerenciado pelo Spring,
 * permitindo que ela seja injetada em outros componentes.
 */
@Service
public class CategoriaService {

    // Lista em memória que simula um banco de dados
    private final List<CategoriaResponse> categorias = new ArrayList<>();

    // Gerador de IDs sequenciais (thread-safe)
    private final AtomicLong contadorId = new AtomicLong(0);

    /**
     * Construtor que inicializa a lista com 2 categorias de exemplo.
     * Assim a API já tem dados para testar assim que a aplicação sobe.
     */
    public CategoriaService() {
        categorias.add(new CategoriaResponse(
                contadorId.incrementAndGet(), "Eletrônicos", "Dispositivos eletrônicos em geral"
        ));
        categorias.add(new CategoriaResponse(
                contadorId.incrementAndGet(), "Periféricos", "Acessórios para computadores"
        ));
    }

    /**
     * Retorna todas as categorias cadastradas.
     */
    public List<CategoriaResponse> listarTodas() {
        return categorias;
    }

    /**
     * Busca uma categoria pelo ID. Lança exceção se não encontrar.
     */
    public CategoriaResponse buscarPorId(Long id) {
        return categorias.stream()
                .filter(c -> c.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new CategoriaNotFoundException(id));
    }

    /**
     * Cria uma nova categoria a partir dos dados recebidos no request.
     * O ID é gerado automaticamente.
     */
    public CategoriaResponse criar(CategoriaRequest request) {
        CategoriaResponse novaCategoria = new CategoriaResponse(
                contadorId.incrementAndGet(),
                request.nome(),
                request.descricao()
        );
        categorias.add(novaCategoria);
        return novaCategoria;
    }
}
