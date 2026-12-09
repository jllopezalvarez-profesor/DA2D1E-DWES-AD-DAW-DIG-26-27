package es.dwes.jllopezalvarez.school.common.services;

import es.dwes.jllopezalvarez.school.common.entities.Teacher;

import java.util.List;
import java.util.Optional;

public interface TeacherService {
    List<Teacher> findAll();

    Teacher save(Teacher teacher);

    Optional<Teacher> findById(String teacherId);

    boolean deleteById(String teacherId);
}
