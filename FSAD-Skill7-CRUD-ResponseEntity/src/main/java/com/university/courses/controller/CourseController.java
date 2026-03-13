package com.university.courses.controller;

import com.university.courses.model.Course;
import com.university.courses.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // -------------------------------------------------------
    // CREATE: POST /courses
    // Adds a new course - returns 201 CREATED or 400 BAD_REQUEST
    // -------------------------------------------------------
    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course) {
        if (course.getTitle() == null || course.getTitle().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: Course title cannot be empty.");
        }
        if (courseService.existsById(course.getCourseId())) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: Course with ID " + course.getCourseId() + " already exists.");
        }
        Course saved = courseService.addCourse(course);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    // -------------------------------------------------------
    // READ ALL: GET /courses
    // Returns all courses - 200 OK or 404 NOT_FOUND if empty
    // -------------------------------------------------------
    @GetMapping
    public ResponseEntity<?> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No courses found in the system.");
        }
        return ResponseEntity.ok(courses);
    }

    // -------------------------------------------------------
    // READ BY ID: GET /courses/{id}
    // Returns course by ID - 200 OK or 404 NOT_FOUND
    // -------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable int id) {
        Optional<Course> course = courseService.getCourseById(id);
        if (course.isPresent()) {
            return ResponseEntity.ok(course.get());
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Error: Course with ID " + id + " not found.");
    }

    // -------------------------------------------------------
    // UPDATE: PUT /courses/{id}
    // Updates a course - 200 OK or 404 NOT_FOUND
    // -------------------------------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id,
                                          @RequestBody Course course) {
        if (course.getTitle() == null || course.getTitle().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: Course title cannot be empty.");
        }
        Optional<Course> updated = courseService.updateCourse(id, course);
        if (updated.isPresent()) {
            return ResponseEntity.ok(updated.get());
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Error: Course with ID " + id + " not found. Cannot update.");
    }

    // -------------------------------------------------------
    // DELETE: DELETE /courses/{id}
    // Deletes a course - 200 OK or 404 NOT_FOUND
    // -------------------------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id) {
        boolean deleted = courseService.deleteCourse(id);
        if (deleted) {
            return ResponseEntity.ok("Course with ID " + id + " deleted successfully.");
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Error: Course with ID " + id + " not found. Cannot delete.");
    }

    // -------------------------------------------------------
    // SEARCH: GET /courses/search/{title}
    // Filters courses by title (case-insensitive)
    // -------------------------------------------------------
    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchByTitle(@PathVariable String title) {
        List<Course> results = courseService.searchByTitle(title);
        if (results.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No courses found matching title: \"" + title + "\"");
        }
        return ResponseEntity.ok(results);
    }
}
