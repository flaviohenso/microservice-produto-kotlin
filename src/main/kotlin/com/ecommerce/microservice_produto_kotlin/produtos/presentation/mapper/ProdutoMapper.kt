package com.ecommerce.microservice_produto_kotlin.produtos

import ProdutoResponseDTO
import com.ecommerce.microservice_produto_kotlin.produtos.domain.entity.Produto

fun Produto.toResponseDTO() = ProdutoResponseDTO(
    id = this.id,
    nome = this.nome,
    descricao = this.descricao,
    preco = this.preco,
    estoque = this.estoque,
    categoria = this.categoria,
    dataCriacao = this.dataCriacao
)