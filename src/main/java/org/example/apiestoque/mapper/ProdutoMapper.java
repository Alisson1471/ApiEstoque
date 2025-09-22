package org.example.apiestoque.mapper;

import org.example.apiestoque.dto.ProdutoRequestDTO;
import org.example.apiestoque.dto.ProdutoResponseDTO;
import org.example.apiestoque.model.Produto;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {

    public Produto convertProdutoResquestToProduto(ProdutoRequestDTO produtoRequest) {
        Produto produto = new Produto();
        produto.setNome(produtoRequest.getNome());
        produto.setDescricao(produtoRequest.getDescricao());
        produto.setPreco(produtoRequest.getPreco());
        produto.setQuantidadeEstoque(produtoRequest.getQuantidadeEstoque());
        return produto;
    }

    public ProdutoResponseDTO convertProdutoToProdutoResponse(Produto produto) {
        ProdutoResponseDTO response = new ProdutoResponseDTO();
        response.setId(produto.getId());
        response.setNome(produto.getNome());
        response.setQuantidadeEstoque(produto.getQuantidadeEstoque());
        response.setPreco(produto.getPreco());
        return response;
    }


}
