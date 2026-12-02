package es.dwes.jllopezalvarez.school.common.repositories;

import es.dwes.jllopezalvarez.school.common.entities.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    List<Student> findAll();

    Student save(Student student);

    Optional<Student> findById(Long studentId);

    boolean deleteById(Long studentId);

}
