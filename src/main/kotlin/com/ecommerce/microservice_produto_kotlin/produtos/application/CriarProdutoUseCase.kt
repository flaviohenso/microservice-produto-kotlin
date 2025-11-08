package com.ecommerce.microservice_produto_kotlin.produtos.application

import com.ecommerce.microservice_produto_kotlin.produtos.domain.entity.Produto
import com.ecommerce.microservice_produto_kotlin.produtos.domain.repository.ProdutoRepositoryPort
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal

open class CriarProdutoUseCase(
    private val repository: ProdutoRepositoryPort
) {
    @Transactional
    open fun executar(
        nome: String,
        descricao: String?,
        preco: BigDecimal,
        estoque: Int,
        categoria: String
    ): Produto {
        val produto = Produto(
            nome = nome,
            descricao = descricao,
            preco = preco,
            estoque = estoque,
            categoria = categoria
        )

        return repository.salvar(produto)
    }
}