package com.ecommerce.microservice_produto_kotlin.produtos.application.usecase

import com.ecommerce.microservice_produto_kotlin.produtos.application.CriarProdutoUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.domain.entity.Produto
import com.ecommerce.microservice_produto_kotlin.produtos.domain.repository.ProdutoRepositoryPort
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.math.BigDecimal

class CriarProdutoUseCaseTest {
    private val repository = mockk<ProdutoRepositoryPort>()
    private val useCase = CriarProdutoUseCase(repository)

    @Test
    fun `deve criar produto com dados validos`() {
        // Given
        val produto = Produto(
            id = 1L,
            nome = "Notebook",
            descricao = "Descrição do Notebook",
            preco = BigDecimal("2500.00"),
            estoque = 10,
            categoria = "Eletrônicos"
        )

        every { repository.salvar(any()) } returns produto

        // When
        val resultado = useCase.executar(
            nome = "Notebook",
            descricao = "Descrição do Notebook",
            preco = BigDecimal("2500.00"),
            estoque = 10,
            categoria = "Eletrônicos"
        )

        // Then
        assertThat(resultado.nome).isEqualTo("Notebook")
        verify { repository.salvar(any()) }
    }
}