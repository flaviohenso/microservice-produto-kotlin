package com.ecommerce.microservice_produto_kotlin.produtos.domain.repository

import com.ecommerce.microservice_produto_kotlin.produtos.domain.entity.Produto

interface ProdutoRepositoryPort {
    fun salvar(produto: Produto): Produto
    fun buscarPorId(id: Long): Produto?
    fun buscarTodos(): List<Produto>
    fun buscarPorCategoria(categoria: String): List<Produto>
    fun deletar(id: Long)
    fun existe(id: Long): Boolean
}