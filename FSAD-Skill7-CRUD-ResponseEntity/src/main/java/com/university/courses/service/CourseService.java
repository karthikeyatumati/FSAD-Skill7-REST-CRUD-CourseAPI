package com.university.courses.service;

import com.university.courses.model.Course;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CourseService {

    // In-memory storage (simulates a database)
    private Map<Integer, Course> courseMap = new HashMap<>();

    // Pre-loaded sample data
    public CourseService() {
        courseMap.put(1, new Course(1, "Java Full Stack",     "6 Months", 25000.00));
        courseMap.put(2, new Course(2, "Python & Django",     "4 Months", 18000.00));
        courseMap.put(3, new Course(3, "React & Node.js",     "5 Months", 22000.00));
        courseMap.put(4, new Course(4, "Data Science",        "6 Months", 30000.00));
        courseMap.put(5, new Course(5, "Cloud Computing",     "3 Months", 15000.00));
    }

    // CREATE
    public Course addCourse(Course course) {
        courseMap.put(course.getCourseId(), course);
        return course;
    }

    // READ ALL
    public List<Course> getAllCourses() {
        return new ArrayList<>(courseMap.values());
    }

    // READ BY ID
    public Optional<Course> getCourseById(int id) {
        return Optional.ofNullable(courseMap.get(id));
    }

    // UPDATE
    public Optional<Course> updateCourse(int id, Course updatedCourse) {
        if (courseMap.containsKey(id)) {
            updatedCourse.setCourseId(id);
            courseMap.put(id, updatedCourse);
            return Optional.of(updatedCourse);
        }
        return Optional.empty();
    }

    // DELETE
    public boolean deleteCourse(int id) {
        if (courseMap.containsKey(id)) {
            courseMap.remove(id);
            return true;
        }
        return false;
    }

    // SEARCH BY TITLE
    public List<Course> searchByTitle(String title) {
        return courseMap.values().stream()
                .filter(c -> c.getTitle().toLowerCase()
                        .contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    // CHECK DUPLICATE ID
    public boolean existsById(int id) {
        return courseMap.containsKey(id);
    }
}
