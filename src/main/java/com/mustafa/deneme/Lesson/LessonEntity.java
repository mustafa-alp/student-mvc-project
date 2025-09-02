package com.mustafa.deneme.Lesson;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "lesson")
@Getter
@Setter
public class LessonEntity {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "default-sequence-generator"
    )
    @Column(name = "id")
    private Long id;
    @Column(name = "lesson1")
    private String lesson1;
    @Column(name = "lesson2")
    private String lesson2;

}
