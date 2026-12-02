package es.dwes.jllopezalvarez.school.common.services;

import es.dwes.jllopezalvarez.school.common.entities.Student;
import es.dwes.jllopezalvarez.school.common.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Optional<Student> findById(Long studentId) {
        return studentRepository.findById(studentId);
    }

    @Override
    public boolean deleteById(Long studentId) {
        return studentRepository.deleteById(studentId);
    }
}
