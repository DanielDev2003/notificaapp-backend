package com.notificaapp.notificaapp_back.model.entity;

import java.util.Collection;
import java.util.List;

import com.notificaapp.notificaapp_back.model.enums.UserRole;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_user")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class User implements UserDetails  {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotBlank
    @Size(min=2, max=50)
    @Column(name = "username")
    private String username;

    @NotBlank
    @Size(min=8, max=256)
    @Column(name = "password")
    private String password;

    @NotBlank
    @Pattern(regexp = "(?i)(?:[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*|\"(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21\\x23-\\x5b\\x5d-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])*\")@(?:(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?|\\[(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?|[a-z0-9-]*[a-z0-9]:(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21-\\x5a\\x53-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])+)\\])", message = "Digite um e-mail padrão válido: _@_._")
    @Column(name = "email", unique = true)
    private String email;

    @NotNull
    @Column(name = "role")
    private UserRole role;

    @NotBlank
    @Size(min=2, max=50)
    @Column(name = "city")
    private String city;

    //Construtor criador para fazer registro de usuario sem passar o ID
    public User(String username, String password, String email, String city, UserRole role){
        this.username = username;
        this.password = password;
        this.email = email;
        this.city = city;
        this.role = role;
    }

    //Metodo sobrescrito da interface UserDetails para trazer todas as autoridades do Usuario (role)
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if(this.role == UserRole.ADMIN) return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"), new SimpleGrantedAuthority("ROLE_USER"), new SimpleGrantedAuthority("ROLE_PREFECTURE"));
        else if (this.role == UserRole.USER) {
            return List.of(new SimpleGrantedAuthority("ROLE_USER"));
        }else{
            return List.of((new SimpleGrantedAuthority("ROLE_PREFECTURE")));
        }
    }

    @Override
    public String getUsername(){
        return username; //email usado para fazer login
    }

    @Override
    public String getPassword(){
        return password;
    }

;
}
