package com.mustafa.deneme.Lesson;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;






@RestController
@RequestMapping("lessons")


public class LessonController {


    private final LessonService lessonService;

    public LessonController(LessonService lessonService){
        this.lessonService = lessonService;
    }

    @PostMapping
    ResponseEntity<LessonEntity> createLesson(@RequestBody LessonEntity lessonEntity) {
        LessonEntity createdLesson = lessonService.createLesson(lessonEntity); 

        return ResponseEntity.ok(createdLesson);
    }

    @GetMapping
    ResponseEntity<List<LessonEntity>> getAllEntities() {

        return ResponseEntity.ok(lessonService.getAllEntities());
    }
    
    @DeleteMapping("/{id}")
    ResponseEntity<LessonEntity> deleteLessonById(@PathVariable("id") Long id){
        lessonService.deleteById(id);
        return ResponseEntity.noContent().build();

    }

    @PutMapping("/{id}")
    ResponseEntity<LessonEntity> updateLessonById(@PathVariable("id") Long id, @RequestBody LessonEntity lessonEntity){
        LessonEntity updatedLesson = lessonService.updateLessonById(id, lessonEntity);
        return ResponseEntity.ok(updatedLesson);
    }

}
