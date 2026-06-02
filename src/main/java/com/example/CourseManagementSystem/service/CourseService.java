package com.example.CourseManagementSystem.service;


import com.example.CourseManagementSystem.entity.Course;
import com.example.CourseManagementSystem.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    public Course getById(Long id){
        return courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found with id: "+ id));
    }

    public Course create(Course course){
        return courseRepository.save(course);
    }

    public Course updateCourse(Course updated,long id){
        Course existing =  getById(id);
        existing.setDescription(updated.getDescription());
        existing.setDuration(updated.getDuration());
        existing.setTitle(updated.getTitle());
        return courseRepository.save(existing);
    }

    public void deleteCourse(Long id){
        courseRepository.deleteById(id);
    }
}
