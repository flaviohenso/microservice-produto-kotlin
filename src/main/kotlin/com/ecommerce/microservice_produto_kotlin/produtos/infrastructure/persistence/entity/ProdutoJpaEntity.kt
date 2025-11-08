package com.ecommerce.microservice_produto_kotlin.produtos.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDateTime


@Entity
@Table(name = "produtos")
data class ProdutoJpaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    
    @Column(nullable = false, length = 100)
    val nome: String,
    
    @Column(length = 500)
    val descricao: String?,
    
    @Column(nullable = false, precision = 10, scale = 2)
    val preco: BigDecimal,
    
    @Column(nullable = false)
    val estoque: Int,
    
    @Column(nullable = false, length = 50)
    val categoria: String,
    
    @Column(name = "data_criacao", nullable = false, updatable = false)
    val dataCriacao: LocalDateTime = LocalDateTime.now()
)