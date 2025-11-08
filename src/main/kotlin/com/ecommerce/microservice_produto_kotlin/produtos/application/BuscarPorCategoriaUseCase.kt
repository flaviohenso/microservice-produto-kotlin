package com.ecommerce.microservice_produto_kotlin.produtos.application

import com.ecommerce.microservice_produto_kotlin.produtos.domain.entity.Produto
import com.ecommerce.microservice_produto_kotlin.produtos.domain.repository.ProdutoRepositoryPort

class BuscarPorCategoriaUseCase(
    private val repository: ProdutoRepositoryPort
) {
    fun executar(categoria: String): List<Produto> = repository.buscarPorCategoria(categoria)
}