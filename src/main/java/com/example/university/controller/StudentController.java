package com.example.university.controller;

import com.example.university.model.Course;
import com.example.university.model.Student;
import com.example.university.model.StudentProfile;
import com.example.university.repository.CourseRepository;
import com.example.university.repository.StudentProfileRepository;
import com.example.university.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository studentRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final CourseRepository courseRepository;

    public StudentController(StudentRepository studentRepository,
                             StudentProfileRepository studentProfileRepository,
                             CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.studentProfileRepository = studentProfileRepository;
        this.courseRepository = courseRepository;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student updatedStudent) {
        Student student = studentRepository.findById(id).orElse(null);

        if (student == null) {
            return null;
        }

        student.setFirstName(updatedStudent.getFirstName());
        student.setLastName(updatedStudent.getLastName());
        student.setEmail(updatedStudent.getEmail());

        return studentRepository.save(student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentRepository.deleteById(id);
        return "Student deleted successfully";
    }

    @PostMapping("/{studentId}/profile/{profileId}")
    public Student assignProfileToStudent(@PathVariable Long studentId, @PathVariable Long profileId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        StudentProfile profile = studentProfileRepository.findById(profileId).orElse(null);

        if (student == null || profile == null) {
            return null;
        }

        student.setProfile(profile);
        return studentRepository.save(student);
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public Student addCourseToStudent(@PathVariable Long studentId, @PathVariable Long courseId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        Course course = courseRepository.findById(courseId).orElse(null);

        if (student == null || course == null) {
            return null;
        }

        student.getCourses().add(course);
        return studentRepository.save(student);
    }
}