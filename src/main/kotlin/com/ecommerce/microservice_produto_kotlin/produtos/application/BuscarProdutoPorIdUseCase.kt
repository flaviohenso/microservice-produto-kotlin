package com.ecommerce.microservice_produto_kotlin.produtos.application

import com.ecommerce.microservice_produto_kotlin.produtos.domain.entity.Produto
import com.ecommerce.microservice_produto_kotlin.produtos.domain.exception.ProdutoNotFoundException
import com.ecommerce.microservice_produto_kotlin.produtos.domain.repository.ProdutoRepositoryPort

class BuscarProdutoPorIdUseCase(
    private val repository: ProdutoRepositoryPort
) {
    fun executar(id: Long): Produto {
        return repository.buscarPorId(id)
            ?: throw ProdutoNotFoundException(id)
    }
}