package com.example.CourseManagementSystem.service;

import com.example.CourseManagementSystem.entity.Course;
import com.example.CourseManagementSystem.entity.Student;
import com.example.CourseManagementSystem.repository.CourseRepository;
import com.example.CourseManagementSystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private CourseRepository courseRepository;
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getById(long id) {
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id: "+ id));
    }

    public Student create(Student student){
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student update) {
        Student existing = getById(id);
        existing.setFirstName(update.getFirstName());
        existing.setLastName(update.getLastName());
        existing.setEmail(update.getEmail());
        return studentRepository.save(existing);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public Student enrrollStudent(Long stId, Long coId){
        Student s = getById(stId);
        Course c = courseRepository.findById(coId).orElseThrow(() -> new RuntimeException("Student not found with id: "+ coId));
        s.getCourses().add(c);
        return studentRepository.save(s);
    }

    public Student removeStudent(Long stId, Long coId){
        Student s = getById(stId);
        Course c = courseRepository.findById(coId).orElseThrow(() -> new RuntimeException("Student not found with id: "+ coId));
        s.getCourses().remove(c);
        return studentRepository.save(s);
    }




}
