package com.ecommerce.microservice_produto_kotlin.produtos.infrastructure.persistence.mapper

import com.ecommerce.microservice_produto_kotlin.produtos.domain.entity.Produto
import com.ecommerce.microservice_produto_kotlin.produtos.infrastructure.persistence.entity.ProdutoJpaEntity


object ProdutoMapper {
    fun ProdutoJpaEntity.toDomain(): Produto {
        return Produto(
            id = this.id,
            nome = this.nome,
            descricao = this.descricao,
            preco = this.preco,
            estoque = this.estoque,
            categoria = this.categoria,
            dataCriacao = this.dataCriacao
        )
    }
    
    fun Produto.toJpaEntity(): ProdutoJpaEntity {
        return ProdutoJpaEntity(
            id = this.id,
            nome = this.nome,
            descricao = this.descricao,
            preco = this.preco,
            estoque = this.estoque,
            categoria = this.categoria,
            dataCriacao = this.dataCriacao
        )
    }
}