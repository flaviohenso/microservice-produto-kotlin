package com.ecommerce.microservice_produto_kotlin.produtos.domain.exception

class ProdutoNotFoundException(id: Long) :
    RuntimeException("Produto não encontrado com id: $id")