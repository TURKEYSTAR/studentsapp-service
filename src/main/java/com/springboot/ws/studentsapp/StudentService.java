package com.springboot.ws.studentsapp;

import io.spring.guides.studentws.Student;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public int getSize() {
        return (int) repository.count();
    }

    public double getMoyenne(String nom, String prenom) {
        return repository.findByNomAndPrenom(nom, prenom)
                .map(StudentEntity::getMoyenne)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Collection<Student> getAllStudents() {
        return repository.findAll().stream()
                .map(this::mapToStudent)
                .collect(Collectors.toList());
    }

    public void createStudent(String nom, String prenom, double moyenne) {
        StudentEntity student = new StudentEntity();
        student.setNom(nom);
        student.setPrenom(prenom);
        student.setMoyenne(moyenne);
        repository.save(student);
    }

    private Student mapToStudent(StudentEntity entity) {
        Student student = new Student();
        student.setNom(entity.getNom());
        student.setPrenom(entity.getPrenom());
        student.setMoyenne(entity.getMoyenne());
        return student;
    }
}
