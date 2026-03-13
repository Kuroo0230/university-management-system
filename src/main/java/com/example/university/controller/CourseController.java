package com.example.university.controller;

import com.example.university.model.Course;
import com.example.university.model.Lesson;
import com.example.university.repository.CourseRepository;
import com.example.university.repository.LessonRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;

    public CourseController(CourseRepository courseRepository, LessonRepository lessonRepository) {
        this.courseRepository = courseRepository;
        this.lessonRepository = lessonRepository;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        return courseRepository.save(course);
    }

    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course updatedCourse) {
        Course course = courseRepository.findById(id).orElse(null);

        if (course == null) {
            return null;
        }

        course.setTitle(updatedCourse.getTitle());
        course.setCredits(updatedCourse.getCredits());

        return courseRepository.save(course);
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseRepository.deleteById(id);
        return "Course deleted successfully";
    }

    @PostMapping("/{courseId}/lessons/{lessonId}")
    public Course addLessonToCourse(@PathVariable Long courseId, @PathVariable Long lessonId) {
        Course course = courseRepository.findById(courseId).orElse(null);
        Lesson lesson = lessonRepository.findById(lessonId).orElse(null);

        if (course == null || lesson == null) {
            return null;
        }

        lesson.setCourse(course);
        lessonRepository.save(lesson);

        return courseRepository.findById(courseId).orElse(null);
    }
}