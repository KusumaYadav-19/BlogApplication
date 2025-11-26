package com.BlogApplication.entities;

import jakarta.persistence.*;
//import jakarta.validation.constraints.*;
import lombok.*;

@Entity
//@Table(name = "Users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ;

    @Column
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column
    private String password;

    @Column
    private int age;

    @Column
    private String gender;


}
