package com.gabriel.SpringBootEstudo.repository;

import com.gabriel.SpringBootEstudo.entity.usuario.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioUsuario extends JpaRepository<UsuarioEntity,Long> {
}
