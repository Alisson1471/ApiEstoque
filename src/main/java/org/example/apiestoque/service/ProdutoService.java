package org.example.apiestoque.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.apiestoque.dto.ProdutoRequestDTO;
import org.example.apiestoque.dto.ProdutoResponseDTO;
import org.example.apiestoque.exception.EntityAlreadyExists;
import org.example.apiestoque.exception.InsufficientStockException;
import org.example.apiestoque.model.Produto;
import org.example.apiestoque.repository.ProdutoRepository;
import org.example.apiestoque.validation.ProdutoPatchValidation;
import org.springframework.stereotype.Service;

import java.util.*;

@RequiredArgsConstructor
@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    private final ProdutoPatchValidation validator;

    private final ObjectMapper objectMapper;
    private final ObjectMapper jacksonObjectMapper;

    public List<ProdutoResponseDTO> listarProdutos() {
//        List<Produto> produtos = produtoRepository.findAll();
//        List<ProdutoResponseDTO> produtosResponseDTOs = new ArrayList<>();
//        for (Produto produto : produtos) {
//           ProdutoResponseDTO produtoResponseDTO = mapper.convertProdutoToProdutoResponse(produto);
//            ProdutoResponseDTO produtoResponseDTO = objectMapper.convertValue(produto, ProdutoResponseDTO.class);
//            produtosResponseDTOs.add(produtoResponseDTO);
//        }
//        return produtosResponseDTOs;
        return produtoRepository.findAll()
                .stream()
                .map(p -> objectMapper.convertValue(p, ProdutoResponseDTO.class))
                .toList();
    }

    public List<ProdutoResponseDTO> listarProdutosByNome(String nome) {
//        List<Produto> lista = produtoRepository.findByNomeLikeIgnoreCase("%" + nome + "%");
        List<Produto> lista = produtoRepository.findByNome(nome);
        if (lista.isEmpty()) {
            throw new EntityNotFoundException("Nenhum produto encontrado!");
        }
        return lista.stream()
                .map(p -> objectMapper.convertValue(p, ProdutoResponseDTO.class))
                .toList();
    }

    public List<ProdutoResponseDTO> listarProdutosByParteNome(String nome) {
        List<Produto> lista = produtoRepository.findByParteNome("%"+nome+"%");
        if (lista.isEmpty()) {
            throw new EntityNotFoundException("Nenhum produto encontrado!");
        }
        return lista.stream()
                .map(p -> objectMapper.convertValue(p, ProdutoResponseDTO.class))
                .toList();
    }

    public List<ProdutoResponseDTO> listarProdutosByPreco(Double preco) {
        List<Produto> lista = produtoRepository.findByPreco(preco);
        if (lista.isEmpty()) {
            throw new EntityNotFoundException("Nenhum produto encontrado!");
        }
        return lista.stream()
                .map(p -> objectMapper.convertValue(p, ProdutoResponseDTO.class))
                .toList();
    }

    public List<ProdutoResponseDTO> listarProdutosByPrecoMenorIgual(Double precoMenorIgual) {
        List<Produto> lista = produtoRepository.findByPrecoIsLess(precoMenorIgual);
        if (lista.isEmpty()) {
            throw new EntityNotFoundException("Nenhum produto encontrado!");
        }
        return lista.stream()
                .map(p -> objectMapper.convertValue(p, ProdutoResponseDTO.class))
                .toList();
    }

    public List<ProdutoResponseDTO> listarProdutosByNomeAndPrecoLessEqual(String nome, Double precoMenorIgual) {
        List<Produto> lista = produtoRepository.findByParteNomeAndPrecoIsLessThan("%"+nome+"%", precoMenorIgual);
        if (lista.isEmpty()) {
            throw new EntityNotFoundException("Nenhum produto encontrado!");
        }

        return lista.stream()
                .map(p -> objectMapper.convertValue(p, ProdutoResponseDTO.class))
                .toList();
    }

    @Transactional
    public int countDeleteProdutosByQuantidadeEstoque(Integer quantidadeEstoque) {
        return produtoRepository.deleteAllByQuantidadeEstoque(quantidadeEstoque);
    }

    public String inserirProduto(ProdutoRequestDTO produtoRequest) {
        Produto exists = produtoRepository.findProdutoByNome(produtoRequest.getNome());
        System.out.println(exists);
        if (exists != null) {
            throw new EntityAlreadyExists("Produto já existente!");
        }
//        Produto produto = mapper.convertProdutoResquestToProduto(produtoRequest);
        Produto produto = objectMapper.convertValue(produtoRequest, Produto.class);
        produtoRepository.save(produto);
        return "Produto inserido com sucesso!";
    }

    public void excluirProduto(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new EntityNotFoundException("Produto não encontrado!");
        }
        produtoRepository.deleteById(id);
    }

    public void atualizarProduto(Long id, ProdutoRequestDTO produtoAtualizado) {
        Produto produtoExists = produtoRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Produto com ID \"" + id + "\" não encontrado"));
//        Produto produto = mapper.convertProdutoResquestToProduto(produtoAtualizado);
        Produto produto = objectMapper.convertValue(produtoAtualizado, Produto.class);
        produto.setId(id);
        produtoRepository.save(produto);
    }

    public void atualizarProdutoParcial(Long id, ProdutoRequestDTO updates) {
        Optional<Produto> produtoExistente = produtoRepository.findById(id);
        if (produtoExistente.isPresent()) {
            Produto produto = produtoExistente.get();

            Produto produtoFinal = validator.validotor(updates, produto);

            produtoRepository.save(produtoFinal);

        } else {
            throw new EntityNotFoundException("Produto com ID "+id+" não encontrado");
        }
    }

    @Transactional
    public void retiradaEstoque(Long id, Integer quantidade) {
        Produto produto = produtoRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Produto com ID \"" + id + "\" não encontrado"));
        if (produto.getQuantidadeEstoque() < quantidade) {
            throw new InsufficientStockException();
        }
        produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() - quantidade);
        produtoRepository.save(produto);
    }

}
