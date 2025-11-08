package com.ecommerce.microservice_produto_kotlin.produtos.application

import com.ecommerce.microservice_produto_kotlin.produtos.domain.exception.ProdutoNotFoundException
import com.ecommerce.microservice_produto_kotlin.produtos.domain.repository.ProdutoRepositoryPort
import org.springframework.transaction.annotation.Transactional

open class DeletarProdutoUseCase(
    private val repository: ProdutoRepositoryPort
) {
    @Transactional
    open fun executar(id: Long) {
        if (!repository.existe(id)) {
            throw ProdutoNotFoundException(id)
        }
        repository.deletar(id)
    }
}