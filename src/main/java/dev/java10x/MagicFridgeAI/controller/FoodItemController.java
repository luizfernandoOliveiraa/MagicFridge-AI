package dev.java10x.MagicFridgeAI.controller;

import dev.java10x.MagicFridgeAI.model.FoodItem;
import dev.java10x.MagicFridgeAI.service.FoodItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodItemController {

    private final FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    @PostMapping()
    public ResponseEntity<FoodItem> item(@RequestBody FoodItem foodItme){
        FoodItem salvo = foodItemService.salvar(foodItme);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping("/listar")
    public ResponseEntity<List<FoodItem>> listar(){
        List<FoodItem> lista = foodItemService.listar();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/buscar/{id}")
    public ResponseEntity<FoodItem> buscarPorId(@PathVariable Long id){
        return foodItemService.buscarPorId(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/alterar/{id}")
    public ResponseEntity<FoodItem> alterar(@PathVariable Long id, @RequestBody FoodItem foodItem){
        return foodItemService.alterarItem(id, foodItem)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        foodItemService.excluir(id);
        return ResponseEntity.noContent().build();
    }

}
