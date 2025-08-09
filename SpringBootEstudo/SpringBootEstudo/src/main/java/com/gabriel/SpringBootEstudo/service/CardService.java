package com.gabriel.SpringBootEstudo.service;

import com.gabriel.SpringBootEstudo.entity.card.CardEntity;
import com.gabriel.SpringBootEstudo.repository.RepositorioCard;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardService {
    @Autowired
    RepositorioCard repositorioCard;
    public ResponseEntity<List<CardEntity>> getCardsAll() {
        List<CardEntity> cards = repositorioCard.findAll();

        if (cards.isEmpty()){
            return  ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok().body(cards);
    }

    public  ResponseEntity<CardEntity> getCardsById(Long id) {
        return repositorioCard.findById(id)
                .map(card -> ResponseEntity.ok().body(card))
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<CardEntity> postCard(CardEntity card) {


        return ResponseEntity.ok(repositorioCard.save(card));
    }

    public ResponseEntity<CardEntity> putCard(CardEntity card) {
        if (card.getId() == null || !repositorioCard.existsById(card.getId())) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(repositorioCard.save(card));

    }

    public ResponseEntity<Void> deleteCard(Long id) {
        if (!repositorioCard.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repositorioCard.deleteById(id);
        return ResponseEntity.ok().build();
    }



}
