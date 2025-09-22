package org.example.apiestoque.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Objeto de resposta com dados do produto")
public class ProdutoResponseDTO {

    @Schema(description = "ID único do produto", example = "1234")
    private Long id;
    private String nome;
    private Integer quantidadeEstoque;
    private Double preco;

}
