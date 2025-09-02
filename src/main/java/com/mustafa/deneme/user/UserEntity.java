package com.mustafa.deneme.user;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@SequenceGenerator(name = "default-sequence-generator", sequenceName = "user_id_seq",
        allocationSize = 1)
@Entity(name = "users")    // Db Entity anatasyonu kod tarafındaki projeksiyonu
@Getter
@Setter
public class UserEntity {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "default-sequence-generator"
    )
    @Column(name = "id")
    private Long id;
    @Column(name = "user_name")
    private String userName;
    @Column(name = "last_name")
    private String lastName;
    @Column(name = "number")
    private int number;
    @Column(name = "role")
    private String role;
    @Column(name = "password")
    private String password;

}
