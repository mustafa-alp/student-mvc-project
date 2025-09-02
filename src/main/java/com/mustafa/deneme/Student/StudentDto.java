package com.mustafa.deneme.Student;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentDto {

    private Long id;

    private String userName;

    private String lastName;

    private String section;

    private int note;
}
