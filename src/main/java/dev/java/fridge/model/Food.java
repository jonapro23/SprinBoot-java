//Model = é o propio objeto de ação e o centro de tudo

package dev.java.fridge.model;

import jakarta.persistence.*;

import java.time.LocalDate;
//Entity = determina que toda a classe vai ser persistida na camada de Repositoryy e ira se conectar com o banco de dados
@Entity
//Table = é meio que uma tabela no banco de dados que pode levar qualquer nome
//Não é obrigatorio colocar nome na tabela
@Table(name = "foodtable")
public class Food {
    //Id = Função de gerar automaticamente em vez de ficar colocando Id manualmente
    @Id
    //GeneratedValue = determinar a forma que o Id sera feito
    //toda vez que adicionar um Id/nova comida ela ira partir do num 1, e a prox comida acrescenta mais 1
    //Ex: Adicionei uma tomate ao cardapio, tomate = 1, agora adicionamos alface ao cardapio, alface = 1 + 1 que
    // vai ser igual a 2
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String name;
    private LocalDate expirationDate;
    private Integer quanty;
    // long id = tabela do banco de dados
    private Long id;

    public Food() {
    }

    public Food(String name, LocalDate expirationDate, Integer quanty, long id) {
        this.name = name;
        this.expirationDate = expirationDate;
        this.quanty = quanty;
        this.id = id;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public Integer getQuanty() {
        return quanty;
    }

    public void setQuanty(Integer quanty) {
        this.quanty = quanty;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
