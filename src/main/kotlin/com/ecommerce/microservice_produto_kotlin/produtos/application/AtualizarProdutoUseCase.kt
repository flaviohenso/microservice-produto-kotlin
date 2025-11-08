package com.ecommerce.microservice_produto_kotlin.produtos.application


import com.ecommerce.microservice_produto_kotlin.produtos.domain.entity.Produto
import com.ecommerce.microservice_produto_kotlin.produtos.domain.exception.ProdutoNotFoundException
import com.ecommerce.microservice_produto_kotlin.produtos.domain.repository.ProdutoRepositoryPort
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal

open class AtualizarProdutoUseCase(
    private val repository: ProdutoRepositoryPort
) {
    @Transactional
    open fun executar(
        id: Long,
        nome: String,
        descricao: String?,
        preco: BigDecimal,
        estoque: Int,
        categoria: String
    ): Produto {
        val produto = repository.buscarPorId(id)
            ?: throw ProdutoNotFoundException(id)

        val produtoAtualizado = produto.atualizar(
            novoNome = nome,
            novaDescricao = descricao,
            novoPreco = preco,
            novoEstoque = estoque,
            novaCategoria = categoria
        )

        return repository.salvar(produtoAtualizado)
    }
}