import java.math.BigDecimal
import java.time.LocalDateTime

data class ProdutoResponseDTO(
    val id: Long?,
    val nome: String,
    val descricao: String?,
    val preco: BigDecimal,
    val estoque: Int,
    val categoria: String,
    val dataCriacao: LocalDateTime
)