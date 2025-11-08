import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import java.math.BigDecimal

@Schema(description = "DTO para criação de produtos")
data class ProdutoRequestDTO(
    @field:NotBlank(message = "Nome é obrigatório")
    @field:Size(min = 3, max = 100)
    @Schema(description = "Nome do produto", example = "Notebook")
    val nome: String,

    @field:Size(max = 500)
    @Schema(description = "Descrição do produto")
    val descricao: String?,

    @field:NotNull
    @field:DecimalMin("0.01")
    @Schema(description = "Preço", example = "2999.99")
    val preco: BigDecimal,

    @field:NotNull
    @field:Min(0)
    @Schema(description = "Estoque", example = "10")
    val estoque: Int,

    @field:NotBlank
    @field:Size(max = 50)
    @Schema(description = "Categoria", example = "Eletrônicos")
    val categoria: String
)