
//Repository = contador de pessoas que entraram no restaurante
// é oque cadastra quantas pessoas entraram no seu estabelecimento e trabalha junto com o banco de dados para um melhor
// gerenciamento de pessoas

package dev.java.fridge.repository;


import dev.java.fridge.model.Food;
import dev.java.fridge.service.FoodService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodRepository extends JpaRepository<Food,Long > {


}
