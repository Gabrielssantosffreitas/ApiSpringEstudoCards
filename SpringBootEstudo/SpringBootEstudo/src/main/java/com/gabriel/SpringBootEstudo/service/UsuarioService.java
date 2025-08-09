package com.gabriel.SpringBootEstudo.service;

import com.gabriel.SpringBootEstudo.entity.usuario.UsuarioEntity;
import com.gabriel.SpringBootEstudo.repository.RepositorioUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    @Autowired
    RepositorioUsuario rePositorioUsuario;

    public ResponseEntity<List<UsuarioEntity>> getUsuariosAll() {
        List<UsuarioEntity> usuarios = rePositorioUsuario.findAll();
        if (usuarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok().body(usuarios);
    }

    public ResponseEntity<UsuarioEntity> getUsuarioById(Long id) {
        return rePositorioUsuario.findById(id)
                .map(usuario -> ResponseEntity.ok().body(usuario))
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<UsuarioEntity> postUsuario(UsuarioEntity usuario) {
        return ResponseEntity.ok(rePositorioUsuario.save(usuario));
    }

    public ResponseEntity<UsuarioEntity> putUsuario(UsuarioEntity usuario) {
        if (usuario.getId() == null || !rePositorioUsuario.existsById(usuario.getId())) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(rePositorioUsuario.save(usuario));
    }

    public ResponseEntity<Void> deleteUsuario(Long id) {
        if (!rePositorioUsuario.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        rePositorioUsuario.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

