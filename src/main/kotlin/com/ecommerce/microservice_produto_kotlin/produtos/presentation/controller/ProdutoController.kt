package com.ecommerce.microservice_produto_kotlin.produtos.presentation.controller

import ProdutoRequestDTO
import ProdutoResponseDTO
import com.ecommerce.microservice_produto_kotlin.produtos.application.AtualizarProdutoUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.application.BuscarPorCategoriaUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.application.BuscarProdutoPorIdUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.application.CriarProdutoUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.application.DeletarProdutoUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.application.ListarTodosProdutosUseCase
import com.ecommerce.microservice_produto_kotlin.produtos.toResponseDTO
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/produtos")
@Tag(name = "Produtos", description = "API de produtos")
class ProdutoController(
    private val criarProdutoUseCase: CriarProdutoUseCase,
    private val buscarProdutoPorIdUseCase: BuscarProdutoPorIdUseCase,
    private val listarTodosProdutosUseCase: ListarTodosProdutosUseCase,
    private val atualizarProdutoUseCase: AtualizarProdutoUseCase,
    private val deletarProdutoUseCase: DeletarProdutoUseCase,
    private val buscarPorCategoriaUseCase: BuscarPorCategoriaUseCase
) {
    
    @PostMapping
    @Operation(summary = "Criar produto")
    fun criarProduto(
        @Valid @RequestBody request: ProdutoRequestDTO
    ): ResponseEntity<ProdutoResponseDTO> {
        val produto = criarProdutoUseCase.executar(
            nome = request.nome,
            descricao = request.descricao,
            preco = request.preco,
            estoque = request.estoque,
            categoria = request.categoria
        )
        
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(produto.toResponseDTO())
    }
    
    @GetMapping
    fun listarTodos(): ResponseEntity<List<ProdutoResponseDTO>> {
        val produtos = listarTodosProdutosUseCase.executar()
        return ResponseEntity.ok(produtos.map { it.toResponseDTO() })
    }
    
    @GetMapping("/{id}")
    fun buscarPorId(
        @PathVariable id: Long
    ): ResponseEntity<ProdutoResponseDTO> {
        val produto = buscarProdutoPorIdUseCase.executar(id)
        return ResponseEntity.ok(produto.toResponseDTO())
    }
    
    @PutMapping("/{id}")
    fun atualizar(
        @PathVariable id: Long,
        @Valid @RequestBody request: ProdutoRequestDTO
    ): ResponseEntity<ProdutoResponseDTO> {
        val produto = atualizarProdutoUseCase.executar(
            id = id,
            nome = request.nome,
            descricao = request.descricao,
            preco = request.preco,
            estoque = request.estoque,
            categoria = request.categoria
        )
        return ResponseEntity.ok(produto.toResponseDTO())
    }
    
    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        deletarProdutoUseCase.executar(id)
        return ResponseEntity.noContent().build()
    }
    
    @GetMapping("/categoria/{categoria}")
    fun buscarPorCategoria(
        @PathVariable categoria: String
    ): ResponseEntity<List<ProdutoResponseDTO>> {
        val produtos = buscarPorCategoriaUseCase.executar(categoria)
        return ResponseEntity.ok(produtos.map { it.toResponseDTO() })
    }
}