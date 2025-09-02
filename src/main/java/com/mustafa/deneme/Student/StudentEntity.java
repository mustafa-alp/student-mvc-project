package com.mustafa.deneme.Student;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@SequenceGenerator(name = "default-sequence-generator", sequenceName = "student_id_seq",
        allocationSize = 1)
@Entity(name = "student") 
@Getter
@Setter
public class StudentEntity {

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
    @Column(name = "section")
    private String section;
    @Column(name = "notes")
    private int note;

}
