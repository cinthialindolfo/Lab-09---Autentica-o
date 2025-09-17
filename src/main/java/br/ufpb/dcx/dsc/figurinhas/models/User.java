package br.ufpb.dcx.dsc.figurinhas.models;

import jakarta.persistence.*;

import java.util.Collection;
import java.util.List;

import br.ufpb.dcx.dsc.figurinhas.services.Board;

@Entity
@Table(name = "tb_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "nome")
    private String nome;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password; // NOVO CAMPO

    @Column(name = "role")
    private String role; // NOVO CAMPO

    @OneToOne
    @JoinColumn(name = "photo_id")
    private Photo photo;

    @OneToMany(mappedBy = "user")
    private List<Album> albuns;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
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

    public Photo getPhoto() {
        return photo;
    }

    public void setPhoto(Photo photo) {
        this.photo = photo;
    }

    public List<Album> getAlbuns() {
        return albuns;
    }

    public void setAlbuns(List<Album> albuns) {
        this.albuns = albuns;
    }

   public CharSequence getPassword() {
    throw new UnsupportedOperationException("Método 'getPassword' não implementado");
    }

    public void setPassword(String encode) {
        throw new UnsupportedOperationException("Método 'setPassword' não implementado");
    }

    public Object getRole() {
        throw new UnsupportedOperationException("Método 'getRole' não implementado");
    }

    public void setRole(String string) {
        throw new UnsupportedOperationException("Método 'setRole' não implementado");
    }

    public List<User> getBoardsShared() {
        throw new UnsupportedOperationException("Método 'getBoardsShared' não implementado");
    }

    public Collection<Board> getBoards() {
        throw new UnsupportedOperationException("Método 'getBoards' não implementado");
    }

    public void setUserId(String string) {
        throw new UnsupportedOperationException("Método 'setUserId' não implementado"); 
    }
}   