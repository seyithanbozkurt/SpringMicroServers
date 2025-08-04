package com.MicroServiceProject.lesson_service.repository;

import com.MicroServiceProject.lesson_service.model.Lesson;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LessonRepository {
    public List<Lesson> lessonList = new ArrayList<>();

    public Lesson addLesson(Lesson lesson){
        lessonList.add(lesson);
        return lesson;
    }

    public Lesson fındById(Long id){
        return lessonList.stream().filter(l->l.getId().equals(id)).findFirst().orElseThrow();
    }

    public List<Lesson> fındAll(){
        return lessonList;
    }
}
