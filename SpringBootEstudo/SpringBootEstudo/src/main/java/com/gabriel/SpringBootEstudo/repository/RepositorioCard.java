package com.gabriel.SpringBootEstudo.repository;

import com.gabriel.SpringBootEstudo.controller.CardController;
import com.gabriel.SpringBootEstudo.entity.card.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioCard extends JpaRepository<CardEntity,Long> {
}
