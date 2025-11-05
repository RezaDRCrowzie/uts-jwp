package com.jwp.uts.uts_rezadwirachadia.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.jwp.uts.uts_rezadwirachadia.domain.Course;

@Service
public class CourseService {

    private final List<Course> courses = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(0);

    public List<Course> findAll() {
        return courses;
    }

    public Course save(Course course) {
        int newId = idCounter.incrementAndGet();
        course.setId(newId);

        courses.add(course);
        return course;
    }
    public boolean delete(Integer id) {
        Optional<Course> courseToDelete = courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst();

        if (courseToDelete.isPresent()) {
            courses.remove(courseToDelete.get());
            return true;
        }
        return false;
    }
}