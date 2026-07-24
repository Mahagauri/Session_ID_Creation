package com.example.auth.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "users")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;

    //NoArgsContructor and AllArgsConstructor are also replaced by Lombok annotations (@NoArgsConstructor and @AllArgsConstructor)

    // public User() {
    // }

    // public User(String name, String email, String password) {
    //     this.name = name;
    //     this.email = email;
    //     this.password = password;
    // }

    // Getters and Setters are replaced by Lombok annotations (@Getter and @Setter)
    

}