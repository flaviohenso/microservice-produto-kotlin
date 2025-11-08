package com.ecommerce.microservice_produto_kotlin.produtos.application

import com.ecommerce.microservice_produto_kotlin.produtos.domain.entity.Produto
import com.ecommerce.microservice_produto_kotlin.produtos.domain.repository.ProdutoRepositoryPort

class ListarTodosProdutosUseCase(
    private val repository: ProdutoRepositoryPort
) {
    fun executar(): List<Produto> = repository.buscarTodos()
}