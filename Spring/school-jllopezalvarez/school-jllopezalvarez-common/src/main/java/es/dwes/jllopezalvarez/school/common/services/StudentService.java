package es.dwes.jllopezalvarez.school.common.services;

import es.dwes.jllopezalvarez.school.common.entities.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    List<Student> findAll();

    Student save(Student student);

    Optional<Student> findById(Long studentId);

    boolean deleteById(Long studentId);
}
