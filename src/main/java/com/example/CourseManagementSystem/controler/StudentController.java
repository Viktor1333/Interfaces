package com.example.CourseManagementSystem.controler;


import com.example.CourseManagementSystem.entity.Course;
import com.example.CourseManagementSystem.entity.Student;
import com.example.CourseManagementSystem.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.service.annotation.DeleteExchange;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getById( @PathVariable long id){
        return studentService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(student));
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable long id, @RequestBody Student update){
        return studentService.updateStudent(id, update);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable long id){
        studentService.deleteStudent(id);
    }

    @PostMapping("/{student_id}/courses/{course_id}")
    public Student enrrollStudent(@PathVariable long stId,@PathVariable Long coId){
        return studentService.enrrollStudent(stId,coId);
    }

    @DeleteMapping("/{student_id}/courses/{course_id}")
    public Student removeStudent(@PathVariable Long studentId,@PathVariable Long courseId){
        return studentService.removeStudent(studentId,courseId);
    }

}
