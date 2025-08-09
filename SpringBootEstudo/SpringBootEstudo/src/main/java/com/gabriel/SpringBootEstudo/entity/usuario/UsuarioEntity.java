package com.gabriel.SpringBootEstudo.entity.usuario;


import jakarta.persistence.*;

import javax.smartcardio.Card;

@Entity
@Table(name = "usuario")
public class UsuarioEntity implements  Comparable<UsuarioEntity> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    @Column(nullable = false)
    private String username;
    @Column(nullable = false)
    private  String nome;
    @Column(nullable = false)
    private  String email;
    @Column(nullable = false)
    private  String senha;


    public UsuarioEntity() {
    }

    public UsuarioEntity(Long id, String username, String nome, String email, String senha) {
        this.id = id;
        this.username = username;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        UsuarioEntity that = (UsuarioEntity) o;
        return id.equals(that.id) && username.equals(that.username) && nome.equals(that.nome) && email.equals(that.email) && senha.equals(that.senha);
    }

    @Override
    public int hashCode() {
        int result = id.hashCode();
        result = 31 * result + username.hashCode();
        result = 31 * result + nome.hashCode();
        result = 31 * result + email.hashCode();
        result = 31 * result + senha.hashCode();
        return result;
    }

    @Override
    public int compareTo(UsuarioEntity o) {
        return this.username.compareTo(o.username);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
