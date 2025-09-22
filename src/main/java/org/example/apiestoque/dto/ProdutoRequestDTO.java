package org.example.apiestoque.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.apiestoque.validation.OnCreate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Objeto para criação/atualização de produto")
public class ProdutoRequestDTO {

    @Schema(description = "Nome do produto", example = "Bolacha")
    @NotBlank(message = "campo não está com valor inserido")
    @NotNull(message = "Campo 'nome' vazio", groups = OnCreate.class)
    private String nome;

    @Schema(description = "Descrição do produto", example = "Bolacha recheado com muito amor e carinho")
    private String descricao;

    @NotNull(message = "Campo 'preco' vazio", groups = OnCreate.class)
    @DecimalMin(value = "0.0", inclusive = false, message = "Valor abaixo de 0")
    private Double preco;

    @NotNull(message = "Campo 'quantidade de estoque' vazio", groups = OnCreate.class)
    @Min(value = 0, message = "Quantidade abaixo de 0")
    private Integer quantidadeEstoque;

}
