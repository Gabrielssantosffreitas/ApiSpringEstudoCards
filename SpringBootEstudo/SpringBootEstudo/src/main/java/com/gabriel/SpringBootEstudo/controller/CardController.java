package com.gabriel.SpringBootEstudo.controller;

import com.gabriel.SpringBootEstudo.entity.card.CardEntity;
import com.gabriel.SpringBootEstudo.repository.RepositorioCard;
import com.gabriel.SpringBootEstudo.service.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin
@RestController
@RequestMapping("/cards")
public class CardController {


    @Autowired
    CardService cardService;

    @GetMapping("/cardsAll")
    public ResponseEntity<List<CardEntity>> getCardsAll() {

        return cardService.getCardsAll();
    }

    @GetMapping("/cardsById/{id}")
    public ResponseEntity<CardEntity> getCardsById(@PathVariable Long id) {

        return cardService.getCardsById(id);
    }

    @PostMapping("/postCard")
    public ResponseEntity<CardEntity> postCard(@RequestBody CardEntity card) {
        return cardService.postCard(card);
    }

    @PutMapping("/putCard")
    public ResponseEntity<CardEntity> putCard(@RequestBody CardEntity card) {
        return cardService.putCard( card);
    }
    @DeleteMapping("/deleteCard/{id}")
    public ResponseEntity<Void> deleteCard( @PathVariable  Long id) {

        return cardService.deleteCard(id);
    }

}
