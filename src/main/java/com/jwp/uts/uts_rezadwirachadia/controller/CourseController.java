package com.jwp.uts.uts_rezadwirachadia.controller;

import java.util.List;
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.*; 

import com.jwp.uts.uts_rezadwirachadia.domain.Course;
import com.jwp.uts.uts_rezadwirachadia.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {


    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.findAll();
    }
    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course) {
        
        if (course.getName() == null || course.getName().trim().isEmpty() ||
            course.getDescription() == null || course.getDescription().trim().isEmpty() ||
            course.getInstructor() == null || course.getInstructor().trim().isEmpty()) {
            

            return new ResponseEntity<>("Semua field (name, description, instructor) wajib diisi.", HttpStatus.BAD_REQUEST);
        }
        Course newCourse = courseService.save(course);
        
        return new ResponseEntity<>(newCourse, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Integer id) {
        
        boolean isDeleted = courseService.delete(id);

        if (isDeleted) {

            return new ResponseEntity<>("Course dengan ID " + id + " berhasil dihapus.", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);
        }
    }
}