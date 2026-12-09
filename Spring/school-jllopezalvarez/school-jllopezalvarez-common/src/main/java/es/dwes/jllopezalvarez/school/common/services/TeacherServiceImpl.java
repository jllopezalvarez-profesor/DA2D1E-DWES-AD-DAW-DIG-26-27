package es.dwes.jllopezalvarez.school.common.services;

import es.dwes.jllopezalvarez.school.common.entities.Teacher;
import es.dwes.jllopezalvarez.school.common.repositories.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public List<Teacher> findAll() {
        return teacherRepository.findAll();
    }

    @Override
    public Teacher save(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public Optional<Teacher> findById(String teacherId) {
        return teacherRepository.findById(teacherId);
    }

    @Override
    public boolean deleteById(String teacherId) {
        return teacherRepository.deleteById(teacherId);
    }
}
