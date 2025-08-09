package com.gabriel.SpringBootEstudo.controller;

import com.gabriel.SpringBootEstudo.entity.usuario.UsuarioEntity;
import com.gabriel.SpringBootEstudo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    UsuarioService usuarioService;

    @GetMapping("/usuariosAll")
    public ResponseEntity<List<UsuarioEntity>> getUsuariosAll() {
        return usuarioService.getUsuariosAll();
    }

    @GetMapping("/usuarioById/{id}")
    public ResponseEntity<UsuarioEntity> getUsuarioById(@PathVariable Long id) {
        return usuarioService.getUsuarioById(id);
    }

    @PostMapping("/postUsuario")
    public ResponseEntity<UsuarioEntity> postUsuario(@RequestBody UsuarioEntity usuario) {
        return usuarioService.postUsuario(usuario);
    }

    @PutMapping("/putUsuario")
    public ResponseEntity<UsuarioEntity> putUsuario(@RequestBody UsuarioEntity usuario) {
        return usuarioService.putUsuario(usuario);
    }

    @DeleteMapping("/deleteUsuario/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Long id) {
        return usuarioService.deleteUsuario(id);
    }
}

