package com.gabriel.SpringBootEstudo.entity.card;

import jakarta.persistence.*;

@Entity
@Table(name = "cards")
public class CardEntity {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long id_usuario;
    @Column(nullable = false)
    private  String front;
    @Column(nullable = false)
    private String back;

    public CardEntity() {
    }

    public CardEntity(String back, String front, Long id) {
        this.back = back;
        this.front = front;
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        CardEntity that = (CardEntity) o;
        return id.equals(that.id) && front.equals(that.front) && back.equals(that.back);
    }

    @Override
    public int hashCode() {
        int result = id.hashCode();
        result = 31 * result + front.hashCode();
        result = 31 * result + back.hashCode();
        return result;
    }


    @Override
    public String toString() {
        return "CardEntity{" +
                "id=" + id +
                ", front='" + front + '\'' +
                ", back='" + back + '\'' +
                '}';
    }

    public Long getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Long id_usuario) {
        this.id_usuario = id_usuario;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFront() {
        return front;
    }

    public void setFront(String front) {
        this.front = front;
    }

    public String getBack() {
        return back;
    }

    public void setBack(String back) {
        this.back = back;
    }
}
