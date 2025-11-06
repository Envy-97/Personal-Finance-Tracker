package org.envy.pft.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter @Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    private String providerId;
    private String firstName;
    private String lastName;
    private String email;
    private String password;

//    private String imageUrl;

}
