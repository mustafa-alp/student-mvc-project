package com.mustafa.deneme.Lesson;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class LessonService {

    private LessonRepository lessonRepository;

    public LessonService(LessonRepository lessonRepository){
        this.lessonRepository = lessonRepository;
    }

    public LessonEntity createLesson(LessonEntity lessonEntity){
        return lessonRepository.save(lessonEntity);
    }

    public List<LessonEntity> getAllEntities(){
        return lessonRepository.findAll();
    }

    public LessonEntity getLesson(Long id){
        return lessonRepository.findById(id).orElse(null);
    }

    public void deleteById(Long id){
        lessonRepository.deleteById(id);
    }

    public LessonEntity updateLessonById(Long id,LessonEntity lessonEntity){
        LessonEntity lesson = lessonRepository.findById(id).orElseThrow(() -> new RuntimeException("Lesson not found"));
        lesson.setLesson1(lessonEntity.getLesson1());
        lesson.setLesson2(lessonEntity.getLesson2());
        return lessonRepository.save(lesson);
    }
}
