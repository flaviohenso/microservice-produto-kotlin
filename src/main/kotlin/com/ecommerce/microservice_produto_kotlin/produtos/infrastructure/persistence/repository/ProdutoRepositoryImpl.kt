package com.ecommerce.microservice_produto_kotlin.produtos.infrastructure.persistence.repository

import com.ecommerce.microservice_produto_kotlin.produtos.domain.entity.Produto
import com.ecommerce.microservice_produto_kotlin.produtos.domain.repository.ProdutoRepositoryPort
import com.ecommerce.microservice_produto_kotlin.produtos.infrastructure.persistence.entity.ProdutoJpaEntity
import com.ecommerce.microservice_produto_kotlin.produtos.infrastructure.persistence.mapper.ProdutoMapper.toDomain
import com.ecommerce.microservice_produto_kotlin.produtos.infrastructure.persistence.mapper.ProdutoMapper.toJpaEntity
import jakarta.persistence.PersistenceContext
import org.springframework.stereotype.Repository
import jakarta.persistence.EntityManager


@Repository
class ProdutoRepositoryImpl(
    @PersistenceContext
    private val entityManager: EntityManager
) : ProdutoRepositoryPort {

    override fun salvar(produto: Produto): Produto {
        val jpaEntity = produto.toJpaEntity()
        entityManager.persist(jpaEntity)
        return jpaEntity.toDomain()
    }

    override fun buscarPorId(id: Long): Produto? {
        return entityManager.find(ProdutoJpaEntity::class.java, id)?.toDomain()
    }

    override fun buscarTodos(): List<Produto> {
        val query = entityManager.createQuery("SELECT p FROM ProdutoJpaEntity p", ProdutoJpaEntity::class.java)
        return query.resultList.map { it.toDomain() }
    }

    override fun buscarPorCategoria(categoria: String): List<Produto> {
        val query = entityManager.createQuery("SELECT p FROM ProdutoJpaEntity p WHERE p.categoria = :categoria", ProdutoJpaEntity::class.java)
        query.setParameter("categoria", categoria)
        return query.resultList.map { it.toDomain() }
    }

    override fun deletar(id: Long) {
        val produto = entityManager.find(ProdutoJpaEntity::class.java, id)
        produto?.let { entityManager.remove(it) }
    }

    override fun existe(id: Long): Boolean {
        return entityManager.find(ProdutoJpaEntity::class.java, id) != null
    }
}