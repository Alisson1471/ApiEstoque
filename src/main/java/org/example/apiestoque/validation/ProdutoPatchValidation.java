package org.example.apiestoque.validation;

import org.example.apiestoque.dto.ProdutoRequestDTO;
import org.example.apiestoque.exception.InsufficientStockException;
import org.example.apiestoque.exception.MultipleValidationException;
import org.example.apiestoque.model.Produto;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class ProdutoPatchValidation {

    public Produto validotor(Map<String, Object> updates, Produto produto) {
        Map<String, String> errors = new HashMap<>();

        if (updates.containsKey("nome")) {
            if (verificaNome((String) updates.get("nome"), errors)) {
                produto.setNome(updates.get("nome").toString());
            }
        }
        if (updates.containsKey("descricao")) {
            produto.setDescricao(updates.get("descricao").toString());
        }
        if (updates.containsKey("preco")) {
            if (verificaPreco((Double) updates.get("preco"), errors)) {
                produto.setPreco((Double) updates.get("preco"));
            }
        }
        if (updates.containsKey("quantidade")) {
            if (verificaQuantidade((Integer) updates.get("quantidade"), errors)) {
                produto.setQuantidadeEstoque((Integer) updates.get("quantidade"));
            }
        }

        if (!errors.isEmpty()) {
            throw new MultipleValidationException(errors);
        }

        return produto;

    }

    public Produto validotor(ProdutoRequestDTO updates, Produto produto) {
        Map<String, String> errors = new HashMap<>();

        if (!updates.getNome().isEmpty()) {
            System.out.println("a");

            if (verificaNome(updates.getNome(), errors)) {
                produto.setNome(updates.getNome());
            }
        }
        if (!updates.getDescricao().isEmpty()) {
            System.out.println("b");
            produto.setDescricao(updates.getDescricao());
        }
        if (updates.getPreco() != null) {
            System.out.println("c");
            if (verificaPreco(updates.getPreco(), errors)) {
                produto.setPreco(updates.getPreco());
            }
        }
        if (updates.getQuantidadeEstoque() != null) {
            System.out.println("d");
            if (verificaQuantidade(updates.getQuantidadeEstoque(), errors)) {
                produto.setQuantidadeEstoque(updates.getQuantidadeEstoque());
            }
        }

        if (!errors.isEmpty()) {
            throw new MultipleValidationException(errors);
        }

        return produto;

    }

    public boolean verificaNome(String nome, Map<String, String> errors) {
        if (nome.length() < 2){
            errors.put("nome", "O nome deve ter pelo menos 2 caracteres");
            return false;
        }
        return true;
    }

    public boolean verificaPreco(Double preco, Map<String, String> errors) {
        if (preco <= 0.0){
            errors.put("preco", "Preço deve ser maior que zero!");
            return false;
        }
        return true;
    }

    public boolean verificaQuantidade(Integer quantidade, Map<String, String> errors) {
        if (quantidade < 0){
            errors.put("quantidade", "Preço deve ser maior que zero!");
            return false;
        }
        return true;
    }

}
