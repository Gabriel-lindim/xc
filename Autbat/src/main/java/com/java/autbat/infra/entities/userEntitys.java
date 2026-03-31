package com.java.autbat.infra.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Table (name = "users")
@Entity
public class userEntitys {


    @Id
    @Column
    @GeneratedValue
    private Long id;
    @JoinColumn (name = "email_users")
    private String email;
    @JoinColumn  (name = "password")
    private String password;

}
