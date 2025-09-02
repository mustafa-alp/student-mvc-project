package com.mustafa.deneme.user;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {

    private Long id;

    private String userName;

    private String lastName;

    private int number;

    private String role;
}
