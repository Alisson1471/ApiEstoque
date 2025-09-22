package org.example.apiestoque.repository;

import org.example.apiestoque.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    Produto findProdutoByNome(String nome);

    // Tem que colocar os '%', para manipular a verificação
    List<Produto> findByNomeLikeIgnoreCase(String nome);

    @Query("SELECT p FROM Produto p WHERE p.preco = :preco")
    List<Produto> findByPreco(Double preco);

    @Query("SELECT p FROM Produto p WHERE p.preco < :preco")
    List<Produto> findByPrecoIsLess(Double preco);

    //Existindo em qualquer pedeço, ele pega
    @Query("SELECT p FROM Produto p WHERE LOWER(p.nome) LIKE LOWER(:nome) and p.preco < :preco ")
    List<Produto> findByParteNomeAndPrecoIsLessThan(String nome, Double preco);

    @Modifying
    @Query("DELETE FROM Produto p WHERE p.quantidadeEstoque = :quantidade")
    int deleteAllByQuantidadeEstoque(Integer quantidade);

    @Query("SELECT p FROM Produto p WHERE p.nome = :nome")
    List<Produto> findByNome(String nome);

    @Query("SELECT p FROM Produto p WHERE LOWER(p.nome) LIKE LOWER(:nome)")
    List<Produto> findByParteNome(String nome);

}
