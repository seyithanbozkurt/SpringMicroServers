package com.MicroServiceProject.student_service.controller;

import com.MicroServiceProject.student_service.model.Student;
import com.MicroServiceProject.student_service.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping
    public Student addStudent(@RequestBody Student student){
        return studentRepository.addStudent(student);
    }

    @GetMapping("{id}")
    public Student findById(@PathVariable Long id){
        return studentRepository.findById(id);
    }

    @GetMapping
    public List<Student> findAll(){
        return studentRepository.findAll();
    }

    @GetMapping("/lesson/{lessonId}")
    public List<Student> findByLessonId(@PathVariable("lessonId") Long lessonId){
        return studentRepository.findByLessonId(lessonId);
    }


}
