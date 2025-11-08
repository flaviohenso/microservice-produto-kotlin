package com.ecommerce.microservice_produto_kotlin.produtos.domain.entity

import java.math.BigDecimal
import java.time.LocalDateTime

data class Produto(
    val id: Long? = null,
    val nome: String,
    val descricao: String?,
    val preco: BigDecimal,
    val estoque: Int,
    val categoria: String,
    val dataCriacao: LocalDateTime = LocalDateTime.now()
) {
    init {
        require(nome.isNotBlank()) { "Nome é obrigatório" }
        require(preco > BigDecimal.ZERO) { "Preço deve ser maior que zero" }
        require(estoque >= 0) { "Estoque não pode ser negativo" }
        require(nome.length in 3..100) { "Nome deve ter entre 3 e 100 caracteres" }
    }

    fun atualizar(
        novoNome: String,
        novaDescricao: String?,
        novoPreco: BigDecimal,
        novoEstoque: Int,
        novaCategoria: String
    ): Produto {
        return copy(
            nome = novoNome,
            descricao = novaDescricao,
            preco = novoPreco,
            estoque = novoEstoque,
            categoria = novaCategoria
        )
    }

    fun reduzirEstoque(quantidade: Int): Produto {
        require(quantidade > 0) { "Quantidade deve ser positiva" }
        require(estoque >= quantidade) {
            "Estoque insuficiente. Disponível: $estoque"
        }
        return copy(estoque = estoque - quantidade)
    }

    fun aumentarEstoque(quantidade: Int): Produto {
        require(quantidade > 0) { "Quantidade deve ser positiva" }
        return copy(estoque = estoque + quantidade)
    }

    fun temEstoqueDisponivel(): Boolean = estoque > 0
}