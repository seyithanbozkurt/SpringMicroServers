package com.MicroServiceProject.lesson_service.controller;

import com.MicroServiceProject.lesson_service.client.StudentClient;
import com.MicroServiceProject.lesson_service.model.Lesson;
import com.MicroServiceProject.lesson_service.procuder.LessonProducer;
import com.MicroServiceProject.lesson_service.repository.LessonRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lesson")
public class LessonController {

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private StudentClient  studentClient;

    @Autowired
    private LessonProducer lessonProducer;

    @PostMapping
    public Lesson addLesson(@RequestBody Lesson lesson) {
        return lessonRepository.addLesson(lesson);
    }

    @GetMapping("/{id}")
    public Lesson fındById(@PathVariable Long id) {
        return lessonRepository.fındById(id);
    }

    @GetMapping
    public List<Lesson> fındByAll(){
        return lessonRepository.fındAll();
    }

    @GetMapping("/with-students")
    public List<Lesson> findAllWithStudent(){
        List<Lesson> lessonList = lessonRepository.fındAll();
        lessonList.forEach(c ->c.setStudentList(studentClient.findByLessonId(c.getId())));
        return lessonList;
    }

    @PostMapping("/notification")
    public ResponseEntity<Lesson> postLessonEvent(@RequestBody Lesson lesson) throws JsonProcessingException {

        lessonProducer.sendLessonTopic(lesson);
        return ResponseEntity.status(HttpStatus.CREATED).body(lesson);
    }



}
