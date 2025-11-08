package com.ecommerce.microservice_produto_kotlin.produtos.infrastructure.config

import com.ecommerce.microservice_produto_kotlin.produtos.application.AtualizarProdutoUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.application.BuscarPorCategoriaUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.application.BuscarProdutoPorIdUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.application.CriarProdutoUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.application.DeletarProdutoUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.application.ListarTodosProdutosUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.domain.repository.ProdutoRepositoryPort
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.transaction.annotation.EnableTransactionManagement

@Configuration
@EnableTransactionManagement
class BeanConfiguration {

    @Bean
    fun criarProdutoUseCase(
        repository: ProdutoRepositoryPort
    ): CriarProdutoUseCase = CriarProdutoUseCase(repository)

    @Bean
    fun buscarProdutoPorIdUseCase(
        repository: ProdutoRepositoryPort
    ): BuscarProdutoPorIdUseCase = BuscarProdutoPorIdUseCase(repository)

    @Bean
    fun listarTodosProdutosUseCase(
        repository: ProdutoRepositoryPort
    ): ListarTodosProdutosUseCase = ListarTodosProdutosUseCase(repository)

    @Bean
    fun atualizarProdutoUseCase(
        repository: ProdutoRepositoryPort
    ): AtualizarProdutoUseCase = AtualizarProdutoUseCase(repository)

    @Bean
    fun deletarProdutoUseCase(
        repository: ProdutoRepositoryPort
    ): DeletarProdutoUseCase = DeletarProdutoUseCase(repository)

    @Bean
    fun buscarPorCategoriaUseCase(
        repository: ProdutoRepositoryPort
    ): BuscarPorCategoriaUseCase = BuscarPorCategoriaUseCase(repository)
}