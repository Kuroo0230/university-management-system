package com.example.university.controller;

import com.example.university.model.StudentProfile;
import com.example.university.repository.StudentProfileRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profiles")
public class StudentProfileController {

    private final StudentProfileRepository studentProfileRepository;

    public StudentProfileController(StudentProfileRepository studentProfileRepository) {
        this.studentProfileRepository = studentProfileRepository;
    }

    @GetMapping
    public List<StudentProfile> getAllProfiles() {
        return studentProfileRepository.findAll();
    }

    @GetMapping("/{id}")
    public StudentProfile getProfileById(@PathVariable Long id) {
        return studentProfileRepository.findById(id).orElse(null);
    }

    @PostMapping
    public StudentProfile createProfile(@RequestBody StudentProfile profile) {
        return studentProfileRepository.save(profile);
    }

    @PutMapping("/{id}")
    public StudentProfile updateProfile(@PathVariable Long id, @RequestBody StudentProfile updatedProfile) {
        StudentProfile profile = studentProfileRepository.findById(id).orElse(null);

        if (profile == null) {
            return null;
        }

        profile.setAddress(updatedProfile.getAddress());
        profile.setPhone(updatedProfile.getPhone());
        profile.setBirthDate(updatedProfile.getBirthDate());

        return studentProfileRepository.save(profile);
    }

    @DeleteMapping("/{id}")
    public String deleteProfile(@PathVariable Long id) {
        studentProfileRepository.deleteById(id);
        return "Profile deleted successfully";
    }
}