package dev.java.fridge.controller;

import dev.java.fridge.model.Food;
import dev.java.fridge.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Controler = função de controlar todas as requisições e da as rotas de todas as ações
//Ex: "Entregue essa comida indo pela escada de cima na mesa 11" o controler está determinando qual rota
// voce deve ir para entregar a comida
@RestController
//RestController = determina qual a função de cada rota
// Ex vire a esquerda e apra a porta para gerenciar os clientes , vire a direita e abra a porta pra gerenciar
// o fluxo das comidas
@RequestMapping("/food")
// RequestMapping = mapear as rotas do Controller
//Ex: Toda vez que o chef entrar pra porta do seu lado esquerdo, o gerente do restaurante ira passar uma rota
// para voce, mesma coisa com a porta direita ira mostrar outra rota diferente para o cozinheiro. e sempre que começar no
// /food ira começar o mapa.
public class FoodController {
    private final FoodService foodService;
    //Injeção da dependencia via construtor
    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }
    //GetMapping = criar uma rota pra pegar as informaçoes do servidor
    @GetMapping
    public List <Food> getAll(){return foodService.getAll();}
    //PostMapping = criar uma rota pra enviar as informaçoes pro servidor
    @PostMapping

    public Food create(@RequestBody Food food){return foodService.save(food);}
}
