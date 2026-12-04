package es.dwes.jllopezalvarez.school.common.repositories;

import es.dwes.jllopezalvarez.school.common.entities.Student;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.*;

@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private final Map<Long, Student> data = new HashMap<>();

    @Override
    public List<Student> findAll() {
        return List.copyOf(data.values());
    }

    @Override
    public Student save(Student student) {
        if (student.getStudentId() == null) {
            student.setStudentId(this.getNextStudentId());
        }
        data.put(student.getStudentId(), student);
        return student;
    }

    @Override
    public Optional<Student> findById(Long studentId) {
        return Optional.ofNullable(data.get(studentId));

        /* Esto es equivalente: */
//        if (data.containsKey(studentId))
//            return Optional.of(data.get(studentId));
//        return Optional.empty();
    }

    @Override
    public boolean deleteById(Long studentId) {
        if (!data.containsKey(studentId))
            return false;
        data.remove(studentId);
        return true;
    }


    private Long getNextStudentId() {
        OptionalLong maxStudentId = data.values().stream().mapToLong(Student::getStudentId).max();
        if (maxStudentId.isEmpty()) {
            return 1L;
        }
        return maxStudentId.orElseThrow() + 1;
    }
}
