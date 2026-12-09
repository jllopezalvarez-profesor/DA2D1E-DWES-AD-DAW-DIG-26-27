package es.dwes.jllopezalvarez.school.common.repositories;

import es.dwes.jllopezalvarez.school.common.entities.Student;
import es.dwes.jllopezalvarez.school.common.entities.Teacher;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TeacherRepositoryImpl implements TeacherRepository {

    private final Map<String, Teacher> data = new HashMap<>();


    @Override
    public List<Teacher> findAll() {
        return List.copyOf(data.values());
    }

    @Override
    public Teacher save(Teacher teacher) {
        data.put(teacher.getTeacherId(), teacher);
        return teacher;
    }

    @Override
    public Optional<Teacher> findById(String teacherId) {
        return Optional.ofNullable(data.get(teacherId));
    }

    @Override
    public boolean deleteById(String teacherId) {
        if (!data.containsKey(teacherId))
            return false;
        data.remove(teacherId);
        return true;
    }
}
