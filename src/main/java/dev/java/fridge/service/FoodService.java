//Service é a ação em cima do model
// Ex: entregue a comida ao cliente
// o objeto de ação o cliente e o service é a ação de entregar comida ao cliente

package dev.java.fridge.service;

import dev.java.fridge.model.Food;
import dev.java.fridge.repository.FoodRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository){
        this.foodRepository = foodRepository;
    }
    //LISTAR
    public List <Food> getAll(){return foodRepository.findAll();}
    //CRIAR
    public Food save(Food food) {return foodRepository.save(food);}
    //DELETAR
    public void delete(Long id) {foodRepository.deleteById(id);}
}
