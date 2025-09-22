package org.example.apiestoque.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;
import org.example.apiestoque.dto.ProdutoRequestDTO;
import org.example.apiestoque.dto.ProdutoResponseDTO;
import org.example.apiestoque.model.Produto;
import org.example.apiestoque.service.ProdutoService;
import org.example.apiestoque.validation.OnCreate;
import org.example.apiestoque.validation.OnPatch;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;


    @GetMapping("/selecionar")
    public ResponseEntity<List<ProdutoResponseDTO>> listarProdutos() {
        return ResponseEntity.status(200).body(produtoService.listarProdutos());
    }
    @Operation(summary = "Busca Produto por nome",
            description = "Retorna um produto pelo seu nome")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Produto encontrado",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ProdutoRequestDTO.class))),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    })
    @GetMapping("/listarProdutosNome/{nome}")
    public ResponseEntity<List<ProdutoResponseDTO>> listarProdutosByNome(@Parameter(description = "Nome do produto a ser buscado") @PathVariable String nome) {
        return ResponseEntity.status(200).body(produtoService.listarProdutosByNome(nome));
    }

    @GetMapping("/listarProdutoParteNome/{nome}")
    public ResponseEntity<List<ProdutoResponseDTO>> listarProdutosByParteNome(@PathVariable String nome) {
        return ResponseEntity.status(200).body(produtoService.listarProdutosByParteNome(nome));
    }

    @GetMapping("/listarProdutosPreco/{preco}")
    public ResponseEntity<List<ProdutoResponseDTO>> listarProdutosByPreco(@PathVariable Double preco) {
        return ResponseEntity.status(200).body(produtoService.listarProdutosByPreco(preco));
    }

    @GetMapping("/listarPorPrecoMenor/{preco}")
    public ResponseEntity<List<ProdutoResponseDTO>> listarProdutosByPrecoMenorIgual(@PathVariable Double preco) {
        return ResponseEntity.status(200).body(produtoService.listarProdutosByPrecoMenorIgual(preco));
    }

    @GetMapping("/listarPorNomeAndPrecoMenorIgual")
    public ResponseEntity<List<ProdutoResponseDTO>> listarProdutosByNomeAndPrecoLessEqual(@RequestParam String nome, Double preco) {
        return ResponseEntity.status(200).body(produtoService.listarProdutosByNomeAndPrecoLessEqual(nome, preco));
    }

    @DeleteMapping("/deleteAllByStockQuantity/{quantidade}")
    public ResponseEntity<String> deleteAllByStockQuantity(@PathVariable Integer quantidade) {
        int deleted_count = produtoService.countDeleteProdutosByQuantidadeEstoque(quantidade);
        return ResponseEntity.status(200).body(deleted_count + " produtos deletados!");
    }

    @PostMapping("/inserir")
    public ResponseEntity<String> inserirProduto(@RequestBody @Validated({OnCreate.class, Default.class}) ProdutoRequestDTO produtoRequest) {
        String retorno = produtoService.inserirProduto(produtoRequest);
        return ResponseEntity.status(201).body(retorno);
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<String> excluirProduto(@PathVariable Long id) {
        produtoService.excluirProduto(id);
        return ResponseEntity.status(200).body("Sucesso");
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<String> atualizarProduto(@PathVariable Long id, @Valid @RequestBody ProdutoRequestDTO produtoAtualizado) {
        produtoService.atualizarProduto(id, produtoAtualizado);
        return ResponseEntity.status(200).body("Produto "+id+" atualizado com sucesso!");
    }

    @PatchMapping("/atualizarParcial/{id}")
    public ResponseEntity<String> atualizarProdutoParcial(@PathVariable Long id, @RequestBody @Validated({OnPatch.class, Default.class}) ProdutoRequestDTO updates) {
        produtoService.atualizarProdutoParcial(id, updates);
        return ResponseEntity.status(200).body("Produto "+id+" atualizado parcialmente com sucesso!");
    }

    @PatchMapping("/retiradaEstoque/{id}")
    public ResponseEntity<String> retiradaEstoque(@PathVariable Long id, @RequestParam Integer quantidade) {
        produtoService.retiradaEstoque(id, quantidade);
        return ResponseEntity.status(200).body("Retirada do estoque realizada com sucesso!");
    }
}
